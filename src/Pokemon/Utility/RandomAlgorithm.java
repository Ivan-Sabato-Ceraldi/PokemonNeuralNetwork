package Pokemon.Utility;

import Pokemon.Battle;

import java.util.Random;
import java.util.function.Function;

public class RandomAlgorithm implements Function<Battle, Integer> {
    private final Random random = new Random();
    private final int i;

    public RandomAlgorithm(int i){
        this.i = i;
    }

    @Override
    public Integer apply(Battle battle) {
        return random.nextInt(0, i);
    }
}
