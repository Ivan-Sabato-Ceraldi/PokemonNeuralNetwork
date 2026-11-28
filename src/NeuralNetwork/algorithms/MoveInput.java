package NeuralNetwork.algorithms;

import Pokemon.Battle;
import Pokemon.Battler;
import Pokemon.Move;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class MoveInput implements Function<Battle, double[]> {
    private final int side;

    public MoveInput(int side){
        this.side = side;
    }

    @Override
    public double[] apply(Battle battle) {
        List<Double> list = new ArrayList<Double>();

        Battler attacker = battle.getCurrentPokemons()[side];
        Battler defender = battle.getCurrentPokemons()[1 - side];
        Move[] moves = attacker.getMoveSet();

        for(Move move : moves){
            list.add((double) move.getCategory());
            list.add((double) move.getType());
            list.add((double) move.getBasePower());
            list.add((double) move. getPriority());
            for (int i : move.getChancesOfStatus()){
                list.add((double) i);
            }
            for (int i : move.getOppStatsChanges()){
                list.add((double) i);
            }
            for (int i : move.getSelfStatsChanges()){
                list.add((double) i);
            }
        }
        list.add((double) attacker.getTyping()[0]);
        list.add((double) attacker.getTyping()[1]);
        list.add((double) defender.getTyping()[0]);
        list.add((double) defender.getTyping()[1]);
        list.add((double) defender.getStatus());
        for (int i = 0; i < 6; i++) {
            if(i == 3 | i == 4 | i == 5) continue;
            list.add((double) attacker.getStats()[i]);
        }
        for (int i = 0; i < 6; i++) {
            if(i == 1 | i == 2 | i == 5) continue;
            list.add((double) defender.getStats()[i]);
        }
        int len = list.size();
        double[] ret = new double[len];
        for (int i = 0; i < len; i++) {
            ret[i] = list.get(i);
        }
        return ret;
    }
}
