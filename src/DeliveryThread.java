
public class DeliveryThread extends Thread {

    private Order order;
    private CityGrid cityGrid;

    // Constructor
    public DeliveryThread(Order order, CityGrid cityGrid) {
        this.order = order;
        this.cityGrid = cityGrid;
    }

    // Executes the delivery process
    @Override
    public void run() {

        DeliveryPartner partner = order.getPartner();

        try {
            System.out.println(
                "Order " + order.getOrderId() + " accepted."
            );

            order.updateStatus(OrderStatus.ACCEPTED);
            Thread.sleep(2000);

            System.out.println(
                "Order " + order.getOrderId() + " is being prepared."
            );

            order.updateStatus(OrderStatus.PREPARING);
            Thread.sleep(2000);

            System.out.println(
                "Order " + order.getOrderId() + " picked up."
            );

            order.updateStatus(OrderStatus.PICKED_UP);
            Thread.sleep(2000);

            System.out.println(
                "Order " + order.getOrderId() + " delivered successfully!"
            );

            order.updateStatus(OrderStatus.DELIVERED);

        } catch (InterruptedException e) {

            System.out.println(
                "Delivery interrupted for Order " + order.getOrderId()
            );

            order.cancel();
            Thread.currentThread().interrupt();

        } finally {

            // Release the delivery partner
            cityGrid.releasePartner(partner);

            System.out.println(
                "Delivery partner released for Order "
                + order.getOrderId()
            );
        }
    }
}
