import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = askBoardSize(scanner);
        int playerCount = askPlayerCount(scanner);
        List<Player> players = askPlayers(scanner, playerCount);

        BoardElementFactory factory = new BoardElementFactory();
        RandomBoardBuilder randomBuilder = new RandomBoardBuilder(n, n, n, new Random(), factory);
        Board board = randomBuilder.build();

        printBoardElements(board);

        Dice dice = new Dice(new RandomDiceRollStrategy(), new Random());
        GameEngine engine = new GameEngine(board, dice, players);

        ConsoleLogger logger = new ConsoleLogger();
        StatsTracker stats = new StatsTracker(players);

        engine.registerObserver(logger);
        engine.registerObserver(stats);

        System.out.println("\nStarting game...\n");
        engine.run();

        printLeaderboard(stats);
        scanner.close();
    }

    private static int askBoardSize(Scanner scanner) {
        while (true) {
            System.out.print("Enter board size n (board is n x n, minimum 3): ");
            String input = scanner.nextLine().trim();
            try {
                int n = Integer.parseInt(input);
                if (n < 3) {
                    System.out.println("Please enter a value >= 3.");
                    continue;
                }
                return n;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static int askPlayerCount(Scanner scanner) {
        while (true) {
            System.out.print("Enter number of players (minimum 2): ");
            String input = scanner.nextLine().trim();
            try {
                int count = Integer.parseInt(input);
                if (count < 2) {
                    System.out.println("At least 2 players are required.");
                    continue;
                }
                return count;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static List<Player> askPlayers(Scanner scanner, int playerCount) {
        List<Player> players = new ArrayList<>();
        Set<String> names = new HashSet<>();

        for (int i = 1; i <= playerCount; i++) {
            while (true) {
                System.out.print("Enter name for player " + i + ": ");
                String name = scanner.nextLine().trim();
                if (name.isEmpty()) {
                    System.out.println("Name cannot be blank.");
                    continue;
                }
                String normalized = name.toLowerCase(Locale.ROOT);
                if (names.contains(normalized)) {
                    System.out.println("Names must be unique.");
                    continue;
                }
                names.add(normalized);
                players.add(new Player(name));
                break;
            }
        }

        return players;
    }

    private static void printBoardElements(Board board) {
        Map<Integer, IBoardElement> elements = board.getElementsByStart();
        System.out.println("\nBoard setup:");
        System.out.println("Snakes and ladders count: " + elements.size());

        List<Map.Entry<Integer, IBoardElement>> entries = new ArrayList<>(elements.entrySet());
        entries.sort(Comparator.comparingInt(Map.Entry::getKey));

        for (Map.Entry<Integer, IBoardElement> entry : entries) {
            IBoardElement element = entry.getValue();
            String label = element.event_type() == BoardElementType.SNAKE ? "Snake" : "Ladder";
            System.out.println(label + " : " + element.start() + " -> " + element.end());
        }
    }

    private static void printLeaderboard(StatsTracker stats) {
        System.out.println("\nFinal leaderboard (first to finish -> last player still active):");
        List<String> leaderboard = stats.getFinalLeaderboard();

        for (int i = 0; i < leaderboard.size(); i++) {
            String player = leaderboard.get(i);
            boolean isLast = (i == leaderboard.size() - 1);
            String tag = isLast ? "(Loser)" : "(Finished)";
            System.out.println((i + 1) + ". " + player + " " + tag
                    + " | Rolls: " + stats.getRolls(player)
                    + " | Snakes: " + stats.getSnakesBitten(player)
                    + " | Ladders: " + stats.getLaddersClimbed(player));
        }
    }
}
