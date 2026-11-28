package NeuralNetwork.algorithms;

import Pokemon.Battle;
import Pokemon.Battler;
import Pokemon.DamageCalculator;
import Pokemon.Move;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class MoveChoiceAlgorithm implements Function<Battle, Integer> {
    private final int side;
    private final DamageCalculator dmgcalc = new DamageCalculator();

    public MoveChoiceAlgorithm(int side){
        this.side = side;
    }

    @Override
    public Integer apply(Battle battle){

        Battler attacker = battle.getCurrentPokemons()[side];
        Battler defender = battle.getCurrentPokemons()[1 - side];
        Move[] moves = attacker.getMoveSet();

        List<Integer> availableMovesIndices = new ArrayList<>(4);
        for (int i = 0; i < 4; i++) {
            if(battle.isChoiceValid(side, i)){
                availableMovesIndices.add(i);
            }
        }
        int[] scores = {100, 100, 100, 100};
        for(int i : availableMovesIndices){
            // STATUS
            if(moves[i].getCategory() == 2) {
                if(moves[i].getMovedexNumber() == 0){
                    scores[i] -= 100;
                } else if(1 <= moves[i].getMovedexNumber() & moves[i].getMovedexNumber() <= 12){
                    boolean fieldConditionAlreadyUp = switch (moves[i].getMovedexNumber()) {
                        case 1 /*Reflect*/ -> battle.getFieldEffects()[5 + side] == 1;
                        case 2 /*Light Screen*/ -> battle.getFieldEffects()[7 + side] == 1;
                        case 3 /*Sun*/ -> battle.getFieldEffects()[0] == 1;
                        case 4 /*Rain*/ -> battle.getFieldEffects()[0] == 2;
                        case 5 /*Sand*/ -> battle.getFieldEffects()[0] == 3;
                        case 6 /*Snow*/ -> battle.getFieldEffects()[0] == 4;
                        case 7 /*Electric Terrain*/ -> battle.getFieldEffects()[1] == 1;
                        case 8 /*Grassy Terrain*/ -> battle.getFieldEffects()[1] == 2;
                        case 9 /*Misty Terrain*/ -> battle.getFieldEffects()[1] == 3;
                        case 10 /*Psychic Terrain*/ -> battle.getFieldEffects()[1] == 4;
                        case 11 /*Trick Room*/ -> battle.getFieldEffects()[2] == 1;
                        case 12 /*Tailwind*/ -> battle.getFieldEffects()[3 + side] == 1;
                        default -> false;
                    };
                    if(fieldConditionAlreadyUp) scores[i] -= 10;
                } else {
                    int[] statusChances = moves[i].getChancesOfStatus();
                    for (int j = 0; j < statusChances.length; j++) {
                        if (statusChances[j] != 0 & defender.getStatus() == j) {
                            scores[i] -= 10;
                        }
                    }
                    int[] oppStatsChanges = moves[i].getOppStatsChanges();
                    for (int j = 0; j < oppStatsChanges.length; j++) {
                        if (oppStatsChanges[j] < 0 & defender.getStatChanges()[j] == -6) {
                            scores[i] -= 10;
                        }
                    }
                    int[] selfStatsChanges = moves[i].getSelfStatsChanges();
                    if (selfStatsChanges[0] > 0 & attacker.getHP() <= attacker.getStats()[0] * 0.3) {
                        scores[i] += 2;
                    }
                    if (selfStatsChanges[0] > 0 & attacker.getHP() >= attacker.getStats()[0] * 0.7) {
                        scores[i] -= 10;
                    }
                    for (int j = 1; j < selfStatsChanges.length; j++) {
                        if (selfStatsChanges[j] > 0 & attacker.getHP() <= attacker.getStats()[0] * 0.3) {
                            scores[i] -= 10;
                        }
                    }
                }
            }
            else{
                int maxDamage = dmgcalc.getMaxDamage(side, battle.getFieldEffects(), attacker, defender, moves[i]);
                if(maxDamage == 0){
                    scores[i] -= 10;
                } else if (maxDamage <= defender.getHP()) {
                    if(moves[i].getPriority() > 0){
                        scores[i] += 6;
                    } else {
                        scores[i] += 4;
                    }
                }
            }
        }
        int maxValue = -1000000000;
        int maxIndex = 0;
        for (int i : availableMovesIndices) {
            if(scores[i] >= maxValue){
                maxIndex = i;
                maxValue = scores[i];
            }
        }
        return maxIndex;
    }
}
