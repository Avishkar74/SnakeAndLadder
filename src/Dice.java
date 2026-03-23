import java.util.Random;

public class Dice {
    private final DiceRollStrategy strategy;
    private final Random random;

    public Dice(DiceRollStrategy strategy, Random random) {
        this.strategy = strategy;
        this.random = random;
    }

    public int roll() {
        return strategy.roll(random);
    }
}
