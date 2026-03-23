public class ConsoleLogger implements GameObserver {
    @Override
    public void onEvent(GameEvent event) {
        switch (event.getType()) {
            case DICE_ROLLED:
                System.out.println(event.get("player") + " rolled " + event.get("roll"));
                break;
            case PLAYER_MOVED:
                int from = (int) event.get("from");
                int to = (int) event.get("to");
                boolean blocked = (boolean) event.get("blocked");
                if (blocked) {
                    System.out.println(event.get("player") + " stays at " + from + " (roll would cross the board)." );
                } else {
                    System.out.println(event.get("player") + " moved from " + from + " to " + to);
                }
                break;
            case SNAKE_BITTEN:
                System.out.println(event.get("player") + " got bitten by a snake: " + event.get("start") + " -> " + event.get("end"));
                break;
            case LADDER_CLIMBED:
                System.out.println(event.get("player") + " climbed a ladder: " + event.get("start") + " -> " + event.get("end"));
                break;
            case PLAYER_FINISHED:
                System.out.println(event.get("player") + " reached " + event.get("finalCell") + " and finished the game.");
                break;
            case GAME_OVER:
                System.out.println("Game over. Loser: " + event.get("loser"));
                break;
            default:
                break;
        }
    }
}
