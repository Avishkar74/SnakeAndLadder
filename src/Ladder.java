public class Ladder implements IBoardElement {
    private final int bottom;
    private final int top;

    public Ladder(int bottom, int top) {
        if (top <= bottom) {
            throw new IllegalArgumentException("Ladder top must be above bottom.");
        }
        this.bottom = bottom;
        this.top = top;
    }

    @Override
    public int start() {
        return bottom;
    }

    @Override
    public int end() {
        return top;
    }

    @Override
    public BoardElementType event_type() {
        return BoardElementType.LADDER;
    }
}
