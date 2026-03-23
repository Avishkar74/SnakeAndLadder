import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class RandomBoardBuilder {
    private final int size;
    private final int snakeCount;
    private final int ladderCount;
    private final Random random;
    private final BoardElementFactory factory;

    public RandomBoardBuilder(int size, int snakeCount, int ladderCount, Random random, BoardElementFactory factory) {
        if (size < 3) {
            throw new IllegalArgumentException("Board size must be at least 3.");
        }
        int possibleStarts = (size * size) - 2;
        if ((snakeCount + ladderCount) > possibleStarts) {
            throw new IllegalArgumentException("Not enough cells to place all snakes and ladders.");
        }
        this.size = size;
        this.snakeCount = snakeCount;
        this.ladderCount = ladderCount;
        this.random = random;
        this.factory = factory;
    }

    public Board build() {
        BoardBuilder builder = new BoardBuilder(size, factory);
        int maxCell = size * size;
        Set<Integer> usedStarts = new HashSet<>();
        Map<Integer, Integer> transitions = new HashMap<>();

        placeElements(builder, BoardElementType.SNAKE, snakeCount, maxCell, usedStarts, transitions);
        placeElements(builder, BoardElementType.LADDER, ladderCount, maxCell, usedStarts, transitions);

        return builder.build();
    }

    private void placeElements(
            BoardBuilder builder,
            BoardElementType type,
            int count,
            int maxCell,
            Set<Integer> usedStarts,
            Map<Integer, Integer> transitions
    ) {
        int created = 0;
        int attempts = 0;
        int maxAttempts = Math.max(5000, count * 2000);

        while (created < count) {
            if (attempts++ > maxAttempts) {
                throw new IllegalStateException("Could not place all " + type.name().toLowerCase() + "s without cycles.");
            }

            int start = randomInRange(2, maxCell - 1);
            if (usedStarts.contains(start)) {
                continue;
            }

            int end;
            if (type == BoardElementType.SNAKE) {
                if (start <= 2) {
                    continue;
                }
                end = randomInRange(1, start - 1);
            } else {
                if (start >= maxCell - 1) {
                    continue;
                }
                end = randomInRange(start + 1, maxCell);
            }

            if (createsCycle(transitions, start, end)) {
                continue;
            }

            if (type == BoardElementType.SNAKE) {
                builder.add_snake(start, end);
            } else {
                builder.add_ladder(start, end);
            }
            usedStarts.add(start);
            transitions.put(start, end);
            created++;
        }
    }

    private int randomInRange(int min, int max) {
        return random.nextInt((max - min) + 1) + min;
    }

    private boolean createsCycle(Map<Integer, Integer> transitions, int start, int end) {
        Map<Integer, Integer> candidate = new HashMap<>(transitions);
        candidate.put(start, end);

        Set<Integer> visited = new HashSet<>();
        Set<Integer> inPath = new HashSet<>();

        for (Integer node : candidate.keySet()) {
            if (dfsHasCycle(node, candidate, visited, inPath)) {
                return true;
            }
        }
        return false;
    }

    private boolean dfsHasCycle(
            int node,
            Map<Integer, Integer> graph,
            Set<Integer> visited,
            Set<Integer> inPath
    ) {
        if (inPath.contains(node)) {
            return true;
        }
        if (visited.contains(node)) {
            return false;
        }

        visited.add(node);
        inPath.add(node);
        Integer next = graph.get(node);
        if (next != null && graph.containsKey(next) && dfsHasCycle(next, graph, visited, inPath)) {
            return true;
        }
        inPath.remove(node);
        return false;
    }
}
