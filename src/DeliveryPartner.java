
public class DeliveryPartner {

    private int partnerId;
    private String name;
    private int x;
    private int y;
    private boolean available;

    // Constructor
    public DeliveryPartner(int partnerId, String name, int x, int y) {
        this.partnerId = partnerId;
        this.name = name;
        this.x = x;
        this.y = y;
        this.available = true;
    }

    // Getter methods
    public int getPartnerId() {
        return partnerId;
    }

    public String getName() {
        return name;
    }

    public synchronized int getX() {
        return x;
    }

    public synchronized int getY() {
        return y;
    }

    // Check availability
    public synchronized boolean isAvailable() {
        return available;
    }

    // Assign partner to an order
    public synchronized boolean assignToOrder() {
        if (available) {
            available = false;
            return true;
        }
        return false;
    }

    // Release partner after delivery
    public synchronized void release() {
        available = true;
    }

    // Update partner location
    public synchronized void updateLocation(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Display partner details
    public void displayDetails() {
        System.out.println("Partner ID: " + partnerId);
        System.out.println("Name: " + name);
        System.out.println("Location: (" + getX() + ", " + getY() + ")");
        System.out.println("Available: " + isAvailable());
    }
}
