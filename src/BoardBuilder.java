import java.util.HashSet;
import java.util.Set;

public class BoardBuilder {
    private final int size;
    private final BoardElementFactory factory;
    private final Set<Integer> usedStarts;
    private final Board board;

    public BoardBuilder(int size, BoardElementFactory factory) {
        this.size = size;
        this.factory = factory;
        this.usedStarts = new HashSet<>();
        this.board = new Board(size);
    }

    public BoardBuilder add_snake(int head, int tail) {
        if (tail >= head) {
            throw new IllegalArgumentException("Snake tail must be below head.");
        }
        addElement(BoardElementType.SNAKE, head, tail);
        return this;
    }

    public BoardBuilder add_ladder(int bottom, int top) {
        if (top <= bottom) {
            throw new IllegalArgumentException("Ladder top must be above bottom.");
        }
        addElement(BoardElementType.LADDER, bottom, top);
        return this;
    }

    private void addElement(BoardElementType type, int start, int end) {
        int maxCell = size * size;
        if (start <= 1 || start >= maxCell) {
            throw new IllegalArgumentException("Element start must be between 2 and " + (maxCell - 1));
        }
        if (!usedStarts.add(start)) {
            throw new IllegalArgumentException("Cell " + start + " already used by another element.");
        }
        board.addElement(factory.create(type.name(), start, end));
    }

    public Board build() {
        return board;
    }
}
