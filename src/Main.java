public class Main {

    public static void main(String[] args) {

        try {
            System.out.println("===== FOOD DELIVERY SYSTEM =====");

            // 1. Create city grid
            CityGrid cityGrid = new CityGrid();

            // 2. Create delivery partners
            DeliveryPartner p1 =
                new DeliveryPartner(1, "Rahul", 2, 3);

            DeliveryPartner p2 =
                new DeliveryPartner(2, "Arun", 10, 10);

            cityGrid.addDeliveryPartner(p1);
            cityGrid.addDeliveryPartner(p2);

            // 3. Create restaurant and customer
            Restaurant restaurant =
                new Restaurant(1, "Pizza House", 5, 5);

            Customer customer =
                new Customer(1, "Amit", 8, 9);

            cityGrid.markLocation(
                restaurant.getX(), restaurant.getY(), 'R'
            );

            cityGrid.markLocation(
                customer.getX(), customer.getY(), 'C'
            );

            // 4. Display city grid
            cityGrid.displayGrid();

            // 5. Create order
            Order order =
                new Order(101, customer, restaurant, 450.0);

            System.out.println("\nOrder placed successfully!");
            System.out.println("Order ID: " + order.getOrderId());

            // 6. Assign nearest delivery partner
            DeliveryPartner partner =
                cityGrid.assignNearestPartner(
                    restaurant.getX(), restaurant.getY()
                );

            order.assignPartner(partner);

            System.out.println(
                "\nAssigned Partner: " + partner.getName()
            );

            // 7. Calculate delivery distance
            double distance =
                Math.abs(restaurant.getX() - customer.getX()) +
                Math.abs(restaurant.getY() - customer.getY());

            // 8. Calculate delivery fee
            PricingStrategy pricing = new NormalPricing();

            double deliveryFee =
                pricing.calculateDeliveryFee(distance);

            double earnings =
                pricing.calculatePartnerEarnings(deliveryFee);

            System.out.println("\n===== BILL DETAILS =====");
            System.out.println("Food Amount: Rs. " + order.getFoodAmount());
            System.out.println("Delivery Distance: " + distance + " km");
            System.out.println("Delivery Fee: Rs. " + deliveryFee);
            System.out.println("Partner Earnings: Rs. " + earnings);
            System.out.println(
                "Total Amount: Rs. " +
                (order.getFoodAmount() + deliveryFee)
            );

            // 9. Start delivery thread
            System.out.println("\n===== DELIVERY TRACKING =====");

            DeliveryThread delivery =
                new DeliveryThread(order, cityGrid);

            delivery.start();

            // Wait for delivery to finish
            delivery.join();

            // 10. Display final status
            System.out.println(
                "\nFinal Order Status: " + order.getStatus()
            );

            System.out.println(
                "Partner Available: " + partner.isAvailable()
            );

            System.out.println("\n===== END OF PROGRAM =====");

        } catch (RestaurantClosedException |
                 NoPartnerAvailableException e) {

            System.out.println("Order Error: " + e.getMessage());

        } catch (InterruptedException e) {

            System.out.println("Main thread interrupted.");
            Thread.currentThread().interrupt();
        }
    }
}
