import java.util.List;
import java.util.Random;

public class DeterministicDiceRollStrategy implements DiceRollStrategy {
    private final List<Integer> values;
    private int index;

    public DeterministicDiceRollStrategy(List<Integer> values) {
        if (values == null || values.isEmpty()) {
            throw new IllegalArgumentException("Deterministic dice values cannot be empty.");
        }
        for (int value : values) {
            if (value < 1 || value > 6) {
                throw new IllegalArgumentException("Dice values must be between 1 and 6.");
            }
        }
        this.values = values;
        this.index = 0;
    }

    @Override
    public int roll(Random random) {
        int value = values.get(index);
        index = (index + 1) % values.size();
        return value;
    }
}
