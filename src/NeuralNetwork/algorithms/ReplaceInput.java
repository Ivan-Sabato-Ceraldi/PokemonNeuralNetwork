package NeuralNetwork.algorithms;

import Pokemon.*;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class ReplaceInput implements Function<Battle, double[]> {
    private final int side;

    public ReplaceInput(int side){
        this.side = side;
    }

    @Override
    public double[] apply(Battle battle) {
        List<Double> list = new ArrayList<Double>();

        Battler defender = battle.getCurrentPokemons()[1 - side];
        Battler[] team = {battle.getTeams()[side].get(0), battle.getTeams()[side].get(1), battle.getTeams()[side].get(2), battle.getTeams()[side].get(3), battle.getTeams()[side].get(4), battle.getTeams()[side].get(5)};

        list.add((double) defender.getTyping()[0]);
        list.add((double) defender.getTyping()[1]);
        list.add((double) defender.getStatus());
        list.add((double) defender.getStats()[5]);

        for(Battler battler : team){
            list.add((double) battler.getStats()[5]);
            list.add((double) battler.getTyping()[0]);
            list.add((double) battler.getTyping()[1]);
            for(Move move: battler.getMoveSet()){
                list.add((double) move.getType());
            }
        }

        int len = list.size();
        double[] ret = new double[len];
        for (int i = 0; i < len; i++) {
            ret[i] = list.get(i);
        }
        return ret;
    }
}
