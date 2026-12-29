public class Customer {
    private final int id;
    private final String name;
    private final int row;
    private final int col;

    public Customer(int id, String name, int row, int col) {
        if (row < 0 || row >= 15 || col < 0 || col >= 15) {
            throw new IllegalArgumentException("Position must be inside the 15x15 grid");
        }
        this.id = id;
        this.name = name;
        this.row = row;
        this.col = col;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getRow() { return row; }
    public int getCol() { return col; }

    @Override
    public String toString() {
        return name + " (" + row + ", " + col + ")";
    }
}