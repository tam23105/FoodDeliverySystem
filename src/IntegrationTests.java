public class IntegrationTests {

    public static void main(String[] args) throws Exception {

        System.out.println("===== INTEGRATION TESTS =====");

        testSurgePricing();
        testRestaurantClosed();
        testNoPartnerAvailable();
        testOrderCancellation();
        testMultipleDeliveries();

        System.out.println("\n===== ALL TESTS COMPLETED =====");
    }

    // TEST 1: Surge Pricing
    static void testSurgePricing() {

        SurgePricing pricing = new SurgePricing(true, false);

        double fee = pricing.calculateDeliveryFee(7);
        double earnings = pricing.calculatePartnerEarnings(fee);

        check(Math.abs(fee - 114.0) < 0.001,
              "Surge delivery fee");

        check(Math.abs(earnings - 91.2) < 0.001,
              "Surge partner earnings");

        System.out.println("TEST 1 PASSED: Surge Pricing");
    }

    // TEST 2: Restaurant Closed Exception
    static void testRestaurantClosed() throws Exception {

        Restaurant restaurant =
            new Restaurant(1, "Pizza House", 5, 5);

        restaurant.setOpen(false);

        Customer customer =
            new Customer(1, "Amit", 8, 9);

        try {
            new Order(101, customer, restaurant, 450.0);

            throw new AssertionError(
                "RestaurantClosedException was not thrown"
            );

        } catch (RestaurantClosedException e) {

            System.out.println(
                "TEST 2 PASSED: Restaurant Closed Exception"
            );
        }
    }

    // TEST 3: No Partner Available Exception
    static void testNoPartnerAvailable() throws Exception {

        CityGrid cityGrid = new CityGrid();

        try {
            cityGrid.assignNearestPartner(5, 5);

            throw new AssertionError(
                "NoPartnerAvailableException was not thrown"
            );

        } catch (NoPartnerAvailableException e) {

            System.out.println(
                "TEST 3 PASSED: No Partner Available Exception"
            );
        }
    }

    // TEST 4: Order Cancellation
    static void testOrderCancellation() throws Exception {

        CityGrid cityGrid = new CityGrid();

        DeliveryPartner partner =
            new DeliveryPartner(1, "Rahul", 2, 3);

        cityGrid.addDeliveryPartner(partner);

        Restaurant restaurant =
            new Restaurant(1, "Pizza House", 5, 5);

        Customer customer =
            new Customer(1, "Amit", 8, 9);

        Order order =
            new Order(102, customer, restaurant, 300.0);

        DeliveryPartner assigned =
            cityGrid.assignNearestPartner(5, 5);

        order.assignPartner(assigned);

        DeliveryThread delivery =
            new DeliveryThread(order, cityGrid);

        delivery.start();

        Thread.sleep(300);

        delivery.interrupt();
        delivery.join();

        check(order.getStatus() == OrderStatus.CANCELLED,
              "Order cancellation");

        check(partner.isAvailable(),
              "Partner release after cancellation");

        System.out.println(
            "TEST 4 PASSED: Order Cancellation and Partner Release"
        );
    }

    // TEST 5: Multiple Simultaneous Deliveries
    static void testMultipleDeliveries() throws Exception {

        CityGrid cityGrid = new CityGrid();

        DeliveryPartner p1 =
            new DeliveryPartner(1, "Rahul", 2, 3);

        DeliveryPartner p2 =
            new DeliveryPartner(2, "Arun", 10, 10);

        cityGrid.addDeliveryPartner(p1);
        cityGrid.addDeliveryPartner(p2);

        Restaurant restaurant =
            new Restaurant(1, "Pizza House", 5, 5);

        Customer c1 =
            new Customer(1, "Amit", 8, 9);

        Customer c2 =
            new Customer(2, "Ravi", 9, 8);

        Order o1 = new Order(201, c1, restaurant, 400);
        Order o2 = new Order(202, c2, restaurant, 500);

        DeliveryPartner assigned1 =
            cityGrid.assignNearestPartner(5, 5);

        o1.assignPartner(assigned1);

        DeliveryPartner assigned2 =
            cityGrid.assignNearestPartner(5, 5);

        o2.assignPartner(assigned2);

        check(assigned1 != assigned2,
              "Different partners assigned");

        DeliveryThread t1 =
            new DeliveryThread(o1, cityGrid);

        DeliveryThread t2 =
            new DeliveryThread(o2, cityGrid);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        check(o1.getStatus() == OrderStatus.DELIVERED,
              "First order delivery");

        check(o2.getStatus() == OrderStatus.DELIVERED,
              "Second order delivery");

        check(p1.isAvailable() && p2.isAvailable(),
              "Both partners released");

        System.out.println(
            "TEST 5 PASSED: Multiple Simultaneous Deliveries"
        );
    }

    static void check(boolean condition, String description) {

        if (!condition) {
            throw new AssertionError(
                "FAILED: " + description
            );
        }
    }
}
