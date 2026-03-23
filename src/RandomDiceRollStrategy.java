import java.util.Random;

public class RandomDiceRollStrategy implements DiceRollStrategy {
    @Override
    public int roll(Random random) {
        return random.nextInt(6) + 1;
    }
}
