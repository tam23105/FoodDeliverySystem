public class Order {
    private final int orderId;
    private final Customer customer;
    private final Restaurant restaurant;
    private final double foodAmount;
    private volatile OrderStatus status = OrderStatus.PLACED;

    public Order(int orderId, Customer customer, Restaurant restaurant,
                 double foodAmount) throws RestaurantClosedException {
        if (!restaurant.isOpen()) {
            throw new RestaurantClosedException(
                    restaurant.getName() + " is closed");
        }
        this.orderId = orderId;
        this.customer = customer;
        this.restaurant = restaurant;
        this.foodAmount = foodAmount;
    }

    public int getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public Restaurant getRestaurant() { return restaurant; }
    public double getFoodAmount() { return foodAmount; }
    public OrderStatus getStatus() { return status; }

    // Moves the order one step forward
    public synchronized boolean updateStatus(OrderStatus next) {
        if (status == OrderStatus.CANCELLED
                || status == OrderStatus.DELIVERED
                || next == OrderStatus.CANCELLED
                || next.ordinal() != status.ordinal() + 1) {
            return false;
        }
        status = next;
        return true;
    }

    // Allowed only before the food is picked up
    public synchronized boolean cancel() {
        if (status == OrderStatus.PICKED_UP
                || status == OrderStatus.DELIVERED
                || status == OrderStatus.CANCELLED) {
            return false;
        }
        status = OrderStatus.CANCELLED;
        return true;
    }
}