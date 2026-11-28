package NeuralNetwork.algorithms;

import Pokemon.*;

import java.util.function.Function;

public class MainChoiceAlgorithm implements Function<Battle, Integer> {
    private final int side;
    private final DamageCalculator dmgcalc = new DamageCalculator();

    public MainChoiceAlgorithm(int side){
        this.side = side;
    }

    @Override
    public Integer apply(Battle battle) {
        Battler attacker = battle.getCurrentPokemons()[side];
        int totalStatChanges = 0;
        for (int i : attacker.getStatChanges()) {
            totalStatChanges += i;
        }
        // SWITCH
        if(totalStatChanges <= -4){
            ReplaceChoiceAlgorithm x = new ReplaceChoiceAlgorithm(side);
            return x.apply(battle);
        }
        // MOVE
        else {
            MoveChoiceAlgorithm x = new MoveChoiceAlgorithm(side);
            return x.apply(battle);
        }
    }

}
