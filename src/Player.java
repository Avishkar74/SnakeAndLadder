public class Player {
    private final String name;
    private int position;
    private boolean active;

    public Player(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be blank.");
        }
        this.name = name.trim();
        this.position = 0;
        this.active = true;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public boolean isActive() {
        return active;
    }

    public void markFinished() {
        this.active = false;
    }
}
