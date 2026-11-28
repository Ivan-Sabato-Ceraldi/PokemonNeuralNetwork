package NeuralNetwork.algorithms;

import Pokemon.Battle;
import Pokemon.Battler;
import Pokemon.DamageCalculator;
import Pokemon.Move;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class ReplaceChoiceAlgorithm implements Function<Battle, Integer> {
    private final int side;

    public ReplaceChoiceAlgorithm(int side){
        this.side = side;
    }

    @Override
    public Integer apply(Battle battle) {
        Battler defender = battle.getCurrentPokemons()[1 - side];
        Battler[] team = {battle.getTeams()[side].get(0), battle.getTeams()[side].get(1), battle.getTeams()[side].get(2), battle.getTeams()[side].get(3), battle.getTeams()[side].get(4), battle.getTeams()[side].get(5)};
        List<Integer> availableSwitchesIndices = new ArrayList<>(6);
        for (int i = 0; i < 6; i++) {
            if(battle.isChoiceValid(side, i + 4)){
                availableSwitchesIndices.add(i);
            }
        }
        int[] scores = {100, 100, 100, 100, 100, 100};
        for (int i : availableSwitchesIndices) {
            for (Move move : team[i].getMoveSet()) {
                if (DamageCalculator.getTypeChart(move.getType(), defender.getTyping()[0]) * DamageCalculator.getTypeChart(move.getType(), defender.getTyping()[1]) >= 2) {
                    scores[i] += 20;
                }
            }
            if(DamageCalculator.getTypeChart(team[i].getTyping()[0], defender.getTyping()[0]) * DamageCalculator.getTypeChart(team[i].getTyping()[0], defender.getTyping()[1]) == 0){
                scores[i] += 20;
            } else if (DamageCalculator.getTypeChart(team[i].getTyping()[0], defender.getTyping()[0]) * DamageCalculator.getTypeChart(team[i].getTyping()[0], defender.getTyping()[1]) < 1) {
                scores[i] += 10;
            }
            for (Move move : defender.getMoveSet()){
                if(DamageCalculator.getTypeChart(move.getType(), team[i].getTyping()[0]) * DamageCalculator.getTypeChart(move.getType(), team[i].getTyping()[1]) >= 2){
                    scores[i] -= 20;
                    break;
                }
            }
            if(team[i].getStats()[5] > defender.getStats()[5]){
                scores[i] += 10;
            }
        }
        int maxValue = -1000000000;
        int maxIndex = 0;
        for (int i : availableSwitchesIndices) {
            if(scores[i] >= maxValue){
                maxIndex = i;
                maxValue = scores[i];
            }
        }
        return maxIndex;
    }
}
