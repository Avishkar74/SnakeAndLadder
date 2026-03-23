import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class GameEvent {
    private final EventType type;
    private final Map<String, Object> payload;

    public GameEvent(EventType type, Map<String, Object> payload) {
        this.type = type;
        this.payload = Collections.unmodifiableMap(new HashMap<>(payload));
    }

    public EventType getType() {
        return type;
    }

    public Map<String, Object> getPayload() {
        return payload;
    }

    public Object get(String key) {
        return payload.get(key);
    }
}
