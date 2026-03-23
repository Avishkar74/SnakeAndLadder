import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameEngine {
    private final Board board;
    private final Dice dice;
    private final List<Player> players;
    private final List<GameObserver> observers;

    public GameEngine(Board board, Dice dice, List<Player> players) {
        if (board == null || dice == null || players == null || players.size() < 2) {
            throw new IllegalArgumentException("Board, dice, and at least two players are required.");
        }
        this.board = board;
        this.dice = dice;
        this.players = new ArrayList<>(players);
        this.observers = new ArrayList<>();
    }

    public void registerObserver(GameObserver observer) {
        if (observer != null) {
            observers.add(observer);
        }
    }

    public void run() {
        int maxCell = board.getMaxCell();

        while (activePlayerCount() > 1) {
            for (Player player : players) {
                if (!player.isActive()) {
                    continue;
                }

                int roll = dice.roll();
                emit(EventType.DICE_ROLLED, mapOf(
                        "player", player.getName(),
                        "roll", roll
                ));

                int from = player.getPosition();
                int intended = from + roll;

                if (intended > maxCell) {
                    emit(EventType.PLAYER_MOVED, mapOf(
                            "player", player.getName(),
                            "from", from,
                            "to", from,
                            "blocked", true
                    ));
                } else {
                    player.setPosition(intended);
                    emit(EventType.PLAYER_MOVED, mapOf(
                            "player", player.getName(),
                            "from", from,
                            "to", player.getPosition(),
                            "blocked", false
                    ));

                    IBoardElement element = board.getElementAt(player.getPosition());
                    if (element != null) {
                        int start = element.start();
                        int end = element.end();
                        player.setPosition(end);

                        EventType type = element.event_type() == BoardElementType.SNAKE
                            ? EventType.SNAKE_BITTEN
                            : EventType.LADDER_CLIMBED;

                        emit(type, mapOf(
                                "player", player.getName(),
                                "start", start,
                                "end", end
                        ));
                    }

                    if (player.getPosition() == maxCell) {
                        player.markFinished();
                        emit(EventType.PLAYER_FINISHED, mapOf(
                                "player", player.getName(),
                                "finalCell", maxCell
                        ));
                    }
                }

                if (activePlayerCount() == 1) {
                    break;
                }
            }
        }

        Player loser = findLastActivePlayer();
        emit(EventType.GAME_OVER, mapOf(
                "loser", loser == null ? "N/A" : loser.getName()
        ));
    }

    private int activePlayerCount() {
        int count = 0;
        for (Player player : players) {
            if (player.isActive()) {
                count++;
            }
        }
        return count;
    }

    private Player findLastActivePlayer() {
        for (Player player : players) {
            if (player.isActive()) {
                return player;
            }
        }
        return null;
    }

    private void emit(EventType type, Map<String, Object> payload) {
        GameEvent event = new GameEvent(type, payload);
        for (GameObserver observer : observers) {
            observer.onEvent(event);
        }
    }

    private Map<String, Object> mapOf(Object... kvPairs) {
        if (kvPairs.length % 2 != 0) {
            throw new IllegalArgumentException("Key/value pairs must be even.");
        }
        Map<String, Object> map = new HashMap<>();
        for (int i = 0; i < kvPairs.length; i += 2) {
            map.put((String) kvPairs[i], kvPairs[i + 1]);
        }
        return map;
    }
}
