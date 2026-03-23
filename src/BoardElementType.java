import java.util.Locale;

public enum BoardElementType {
    SNAKE,
    LADDER;

    public static BoardElementType from(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Element type cannot be null.");
        }
        String normalized = value.trim().toUpperCase(Locale.ROOT);
        return BoardElementType.valueOf(normalized);
    }
}