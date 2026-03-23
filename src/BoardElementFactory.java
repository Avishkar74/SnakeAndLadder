public class BoardElementFactory {
    public IBoardElement create(String type, int start, int end) {
        switch (BoardElementType.from(type)) {
            case SNAKE:
                return new Snake(start, end);
            case LADDER:
                return new Ladder(start, end);
            default:
                throw new IllegalArgumentException("Unsupported element type: " + type);
        }
    }
}
