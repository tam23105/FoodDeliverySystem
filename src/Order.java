public class Order {
    private final int orderId;
    private final Customer customer;
    private final Restaurant restaurant;
    private final double foodAmount;
    private volatile OrderStatus status = OrderStatus.PLACED;
    private DeliveryPartner partner;

    public Order(int orderId, Customer customer, Restaurant restaurant, double foodAmount)
            throws RestaurantClosedException {
        if (orderId <= 0) {
            throw new IllegalArgumentException("Order ID must be positive");
        }
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }
        if (restaurant == null) {
            throw new IllegalArgumentException("Restaurant cannot be null");
        }
        if (!Double.isFinite(foodAmount) || foodAmount < 0) {
            throw new IllegalArgumentException("Food amount must be a non-negative finite value");
        }
        if (!restaurant.isOpen()) {
            throw new RestaurantClosedException(restaurant.getName() + " is closed");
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

    public synchronized void assignPartner(DeliveryPartner partner) {
        if (partner == null) {
            throw new IllegalArgumentException("Partner cannot be null");
        }
        if (this.partner != null) {
            throw new IllegalStateException("Partner already assigned");
        }
        this.partner = partner;
    }

    public synchronized DeliveryPartner getPartner() {
        return partner;
    }

    // Moves the order one step forward, e.g. PLACED to ACCEPTED.
    public synchronized boolean updateStatus(OrderStatus next) {
        if (next == null || status == OrderStatus.CANCELLED || status == OrderStatus.DELIVERED
                || next.ordinal() != status.ordinal() + 1
                || next == OrderStatus.CANCELLED) {
            return false;
        }
        status = next;
        return true;
    }

    // Allowed only before the food is picked up.
    public synchronized boolean cancel() {
        if (status == OrderStatus.PICKED_UP || status == OrderStatus.DELIVERED
                || status == OrderStatus.CANCELLED) {
            return false;
        }
        status = OrderStatus.CANCELLED;
        return true;
    }
}