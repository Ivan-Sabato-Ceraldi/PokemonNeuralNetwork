# PokemonNeuralNetwork

> **Pure Java Pokémon Battle Simulator & From-Scratch Multi-Layer Perceptron**  
> A concurrent, object-oriented Pokémon battle engine paired with a custom-built feedforward neural network trained via backpropagation to predict optimal battle moves and Pokémon switches—implemented entirely in standard Java with zero external ML libraries.

---

## Overview

**PokemonNeuralNetwork** combines two core components built from the ground up:

1. **Multi-Threaded Pokémon Battle Engine (`Pokemon` package):** A full 6v6 turn-based battle simulator supporting all 151 Generation I Pokémon, 115 competitive moves, an 18-type effectiveness chart, stat stages, weather/terrain/screen field conditions, priority brackets, and synchronized thread execution between `Battle` and competing `Trainer` agents.
2. **Custom Neural Network Framework (`NeuralNetwork` package):** A modular, from-scratch feedforward neural network (`NeuralNetwork`, `NetworkBuilder`, `FullyConnectedLayer`, `MatrixUtility`) with ReLU/Leaky-ReLU activations and gradient descent backpropagation, trained via behavioral cloning against domain-specific heuristic decision algorithms (`MoveChoiceAlgorithm`, `ReplaceChoiceAlgorithm`, `MainChoiceAlgorithm`).

---

## Project Architecture

```text
.
├── PokeProject.iml
└── src/
    ├── NeuralNetwork/
    │   ├── Main.java                       # Generates 120k battles, builds, trains & evaluates the MLP
    │   ├── algorithms/
    │   │   ├── MainChoiceAlgorithm.java    # High-level policy deciding between attacking and switching
    │   │   ├── MoveChoiceAlgorithm.java    # Heuristic scoring engine for selecting optimal moves (0–3)
    │   │   ├── ReplaceChoiceAlgorithm.java # Heuristic scoring engine for selecting team replacements (0–5)
    │   │   ├── MoveInput.java              # Feature extractor encoding move/battler state into double[]
    │   │   └── ReplaceInput.java           # Feature extractor encoding full-team matchup state into double[]
    │   ├── layers/
    │   │   ├── Layer.java                  # Abstract doubly-linked layer base class (forward & backprop)
    │   │   ├── FullyConnectedLayer.java    # Dense layer with Gaussian weight init, ReLU & Leaky-ReLU grad
    │   │   └── MatrixUtility.java          # Vector and matrix addition and scalar multiplication utilities
    │   └── network/
    │       ├── NeuralNetwork.java          # Feedforward network implementing Function<Battle, Integer>
    │       └── NetworkBuilder.java         # Builder pattern for constructing multi-layer architectures
    └── Pokemon/
        ├── Main.java                       # Entry point for running a multi-threaded 6v6 arena match
        ├── PokemonArena.java               # Synchronized match loop coordinating Trainer and Battle threads
        ├── Battle.java                     # Turn execution engine, priority ordering, field & KO handling
        ├── Team.java                       # 6-Pokémon roster with custom monitor wait/notify synchronization
        ├── Trainer.java                    # Runnable agent executing pluggable move & replacement policies
        ├── Pokemon.java                    # Abstract base class for base stats, typing, and move pools
        ├── Battler.java                    # Battle-ready Pokémon instance (IVs, EVs, nature, HP, status, stages)
        ├── Move.java                       # Move representation (category, base power, PP, priority, side effects)
        ├── DamageCalculator.java           # Type chart, STAB, crit, weather, terrain, screens & damage formula
        ├── Database/
        │   ├── Pokedex.java                # Static database of 151 Pokémon (base stats, types, learnsets)
        │   └── Movedex.java                # Static database of 115 moves (power, accuracy, stat/status effects)
        ├── Exceptions/
        │   ├── BattleNotFoundException.java
        │   ├── IllegalBattleAction.java
        │   ├── InsufficientTeamMembersException.java
        │   ├── MissingAlgorithmException.java
        │   ├── MovedexOutOfBoundsException.java
        │   ├── NoPPLeftException.java
        │   └── PokedexOutOfBoundsException.java
        └── Utility/
            ├── Monitor.java                # Thread synchronization monitor for turn completion
            ├── MyThread.java               # Custom Thread wrapper retaining Runnable target metadata
            └── RandomAlgorithm.java        # Baseline stochastic policy implementing Function<Battle, Integer>
```

---

## Key Technical Features

### 1. Custom Neural Network (`NeuralNetwork`)
* **Doubly-Linked Layer Pipeline (`Layer`, `FullyConnectedLayer`):** Each layer maintains references to `_previousLayer` and `_nextLayer`, recursively propagating activations forward (`getOutput`) and gradients backward (`backPropagation`).
* **Activation & Optimization:** Uses Gaussian random weight initialization (`Random(SEED)`), ReLU forward activation, Leaky-ReLU derivative (`leak = 0.01`) during backpropagation to prevent dead neurons, and one-hot error vectors (`getErrors`).
* **Fluent Construction (`NetworkBuilder`):**
  ```java
  NetworkBuilder builderMove = new NetworkBuilder(
      moveInput.apply(battlesTrain.get(0)).length,
      256 * 100,
      0,
      moveInput,
      moveChoiceAlgorithm
  );
  builderMove.addFullyConnectedLayer(20, 0.1, SEED);
  builderMove.addFullyConnectedLayer(15, 0.1, SEED);
  builderMove.addFullyConnectedLayer(10, 0.1, SEED);
  builderMove.addFullyConnectedLayer(4, 0.1, SEED);
  NeuralNetwork moveNet = builderMove.build();
  ```
* **Unified Policy Interface:** Because `NeuralNetwork` implements `java.util.function.Function<Battle, Integer>`, a trained network can be plugged directly into any `Trainer` via `trainer.setAlgorithms(moveNet, replaceNet)` as a drop-in replacement for rule-based heuristics.

### 2. Feature Engineering & Expert Heuristics (`NeuralNetwork.algorithms`)
* **`MoveInput` & `MoveChoiceAlgorithm`:** Encodes all 4 available moves (category, type, base power, priority, status chances, self/opponent stat modifiers), both active Pokémon's typings, opponent status, and relevant offensive/defensive stats into a flat `double[]` feature vector. Labels are generated by `MoveChoiceAlgorithm`, which scores status/setup/field moves (checking active screens, weather, terrains, Trick Room, Tailwind, and stat caps) alongside damage-dealing moves via `DamageCalculator.getMaxDamage(...)`.
* **`ReplaceInput` & `ReplaceChoiceAlgorithm`:** Encodes the opposing active Pokémon's typing, status, and speed together with all 6 team members' speeds, typings, and move types, scoring switch-ins based on offensive super-effective coverage, defensive resistances/immunities, and speed advantage.
* **`MainChoiceAlgorithm`:** Automatically triggers a tactical switch (`ReplaceChoiceAlgorithm`) when cumulative negative stat drops reach $\le -4$, otherwise selecting a move (`MoveChoiceAlgorithm`).

### 3. Concurrent Pokémon Battle Engine (`Pokemon`)
* **Custom Thread Synchronization (`PokemonArena`, `Team`, `Monitor`, `MyThread`):** Runs `Battle` and both `Trainer` instances concurrently on separate threads, using custom `doWait()` / `doNotify()` monitor primitives on `Team` and `Monitor` to coordinate simultaneous turn selection and mid-turn faint replacement interruptions without race conditions.
* **Authentic Battle Mechanics (`DamageCalculator`, `Battle`, `Battler`):**
  * Full $19 \times 19$ type-effectiveness matrix (`typeChart`).
  * Physical (`Atk`/`Def`) vs. Special (`SpA`/`SpD`) split, STAB ($1.5\times$), critical hits (stage multipliers $1/24 \rightarrow 1/8 \rightarrow 1/2 \rightarrow 1$ ignoring unfavorable stat stages), and $[0.85, 1.00]$ damage rolls.
  * Weather (`Sun`, `Rain`, `Sand`, `Snow`), Terrains (`Electric`, `Grassy`, `Misty`, `Psychic`), Screens (`Reflect`, `Light Screen`), `Trick Room`, `Tailwind`, `Protect`, and primary status conditions (`Poison`, `Freeze`, `Paralysis`, `Burn`, `Sleep`, `Flinch`).

---

## Getting Started

### Prerequisites
* **Java Development Kit (JDK) 21 or higher** (uses modern `switch` expressions and unnamed class `static void main` entry points).

### Running the Neural Network Training Pipeline
Compile all sources and run `NeuralNetwork.Main` to generate 100,000 training battles and 20,000 test battles, then train the move-selection network over 20 epochs:

```bash
javac -d out src/Pokemon/Exceptions/*.java src/Pokemon/Database/*.java src/Pokemon/Utility/*.java src/Pokemon/*.java src/NeuralNetwork/layers/*.java src/NeuralNetwork/algorithms/*.java src/NeuralNetwork/network/*.java src/NeuralNetwork/Main.java
java -cp out NeuralNetwork.Main
```

### Running a Multi-Threaded Arena Simulation
To watch two `Trainer` threads battle in real time inside `PokemonArena`:

```bash
java -cp out Pokemon.Main
```
