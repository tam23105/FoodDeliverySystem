public class Restaurant {
    private final int id;
    private final String name;
    private final int x;
    private final int y;
    private volatile boolean open = true;

    public Restaurant(int id, String name, int x, int y) {
        if (id <= 0) {
            throw new IllegalArgumentException("Restaurant ID must be positive");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Restaurant name cannot be empty");
        }
        if (x < 0 || x >= 15 || y < 0 || y >= 15) {
            throw new IllegalArgumentException("Position must be inside the 15x15 grid");
        }
        this.id = id;
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getX() { return x; }
    public int getY() { return y; }
    public boolean isOpen() { return open; }
    public void setOpen(boolean open) { this.open = open; }
}