package NeuralNetwork;

import static java.util.Collections.shuffle;

import NeuralNetwork.algorithms.*;
import NeuralNetwork.network.*;
import Pokemon.*;
import Pokemon.Utility.Monitor;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    static void main(String[] args) {


        MoveChoiceAlgorithm moveChoiceAlgorithm = new MoveChoiceAlgorithm(0);
        MoveInput moveInput = new MoveInput(0);
        Random random = new Random();
        Monitor monitor = new Monitor();
        long SEED = 123;

        System.out.println("Starting data loading...");

        List<Battle> battlesTrain = new ArrayList<Battle>(100000);
        List<Battle> battlesTest = new ArrayList<Battle>(20000);

        for (int i = 0; i < 100000; i++) {
            Battler[] battlers0 = new Battler[6];
            for (int j = 0; j < 6; j++) {
                Battler battler = new Battler(random.nextInt(1, 152));
                int[] moveset = {13, 29, 36, 42};
                battler.setMoveSetNumbers(moveset);
                battlers0[j] = battler;


            }
            Team team0 = new Team(battlers0, i*2);
            Battler[] battlers1 = new Battler[6];
            for (int j = 0; j < 6; j++) {
                Battler battler = new Battler(random.nextInt(1, 152));
                int[] moveset = {13, 29, 36, 42};
                battler.setMoveSetNumbers(moveset);
                battlers1[j] = battler;

            }
            Team team1 = new Team(battlers1, i*2 +1);
            battlesTrain.add(new Battle(i, team0, team1, monitor));
        }
        for (int i = 0; i < 20000; i++) {
            Battler[] battlers0 = new Battler[6];
            for (int j = 0; j < 6; j++) {
                Battler battler = new Battler(random.nextInt(1, 152));
                int[] moveset = {13, 29, 36, 42};
                battler.setMoveSetNumbers(moveset);
                battlers0[j] = battler;
            }
            Team team0 = new Team(battlers0, i*2);
            Battler[] battlers1 = new Battler[6];
            for (int j = 0; j < 6; j++) {
                Battler battler = new Battler(random.nextInt(1, 152));
                int[] moveset = {13, 29, 36, 42};
                battler.setMoveSetNumbers(moveset);
                battlers1[j] = battler;
            }
            Team team1 = new Team(battlers1, i*2 +1);
            battlesTest.add(new Battle(i, team0, team1, monitor));
        }



        System.out.println("Train size: " + battlesTrain.size());
        System.out.println("Test size: " + battlesTest.size());

        NetworkBuilder builderMove = new NetworkBuilder(moveInput.apply(battlesTrain.get(0)).length,256*100, 0, moveInput, moveChoiceAlgorithm);
        builderMove.addFullyConnectedLayer(20, 0.1, SEED);
        builderMove.addFullyConnectedLayer(15, 0.1, SEED);
        builderMove.addFullyConnectedLayer(10, 0.1, SEED);
        builderMove.addFullyConnectedLayer(4, 0.1, SEED);
        NeuralNetwork moveNet = builderMove.build();

        int epochs = 20;

        float moveRate = moveNet.test(battlesTest);
        System.out.println("Pre training success rate: " + moveRate);


        for(int i = 0; i < epochs; i++){
            shuffle(battlesTrain);
            moveNet.train(battlesTrain);
            moveRate = moveNet.test(battlesTest);
            System.out.println("Success rate after round " + i + ": " + moveRate);
        }

    }
}
