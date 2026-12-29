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
    public void setStatus(OrderStatus status) { this.status = status; }
}