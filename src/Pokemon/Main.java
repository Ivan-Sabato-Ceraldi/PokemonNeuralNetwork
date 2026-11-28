package Pokemon;

import Pokemon.Utility.MyThread;

public class Main {
    static void main(String[] args) {
        Battler charmander = new Battler(4);
        Battler squirtle = new Battler(7);
        int[] moveset = {13, 29, 36, 42}; //tackle, ember, water gun, thunder shock
        charmander.setMoveSetNumbers(moveset);
        squirtle.setMoveSetNumbers(moveset);
        Battler[] charmenders = {charmander.copy(), charmander.copy(), charmander.copy(), charmander.copy(), charmander.copy(), charmander.copy()};
        Battler[] squirtles = {squirtle.copy(), squirtle.copy(), squirtle.copy(), squirtle.copy(), squirtle.copy(), squirtle.copy()};
        Trainer trainer0 = new Trainer(0, charmenders);
        Trainer trainer1 = new Trainer(1, squirtles);
        MyThread arena = new MyThread(new PokemonArena(trainer0, trainer1));
        arena.start();
    }
}
