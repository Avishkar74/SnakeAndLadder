import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StatsTracker implements GameObserver {
    private final Map<String, Integer> rollsByPlayer;
    private final Map<String, Integer> snakesByPlayer;
    private final Map<String, Integer> laddersByPlayer;
    private final List<String> finishOrder;
    private String loser;

    public StatsTracker(List<Player> players) {
        this.rollsByPlayer = new HashMap<>();
        this.snakesByPlayer = new HashMap<>();
        this.laddersByPlayer = new HashMap<>();
        this.finishOrder = new ArrayList<>();
        for (Player player : players) {
            rollsByPlayer.put(player.getName(), 0);
            snakesByPlayer.put(player.getName(), 0);
            laddersByPlayer.put(player.getName(), 0);
        }
    }

    @Override
    public void onEvent(GameEvent event) {
        String playerName;
        switch (event.getType()) {
            case DICE_ROLLED:
                playerName = (String) event.get("player");
                rollsByPlayer.put(playerName, rollsByPlayer.get(playerName) + 1);
                break;
            case SNAKE_BITTEN:
                playerName = (String) event.get("player");
                snakesByPlayer.put(playerName, snakesByPlayer.get(playerName) + 1);
                break;
            case LADDER_CLIMBED:
                playerName = (String) event.get("player");
                laddersByPlayer.put(playerName, laddersByPlayer.get(playerName) + 1);
                break;
            case PLAYER_FINISHED:
                playerName = (String) event.get("player");
                finishOrder.add(playerName);
                break;
            case GAME_OVER:
                loser = (String) event.get("loser");
                break;
            default:
                break;
        }
    }

    public List<String> getFinalLeaderboard() {
        List<String> leaderboard = new ArrayList<>(finishOrder);
        if (loser != null) {
            leaderboard.add(loser);
        }
        return leaderboard;
    }

    public int getRolls(String player) {
        return rollsByPlayer.getOrDefault(player, 0);
    }

    public int getSnakesBitten(String player) {
        return snakesByPlayer.getOrDefault(player, 0);
    }

    public int getLaddersClimbed(String player) {
        return laddersByPlayer.getOrDefault(player, 0);
    }
}
