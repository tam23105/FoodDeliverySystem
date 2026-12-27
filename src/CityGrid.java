
import java.util.ArrayList;

public class CityGrid {

    private static final int SIZE = 15;

    private char[][] cityGrid;
    private ArrayList<DeliveryPartner> partners;

    // Constructor
    public CityGrid() {
        cityGrid = new char[SIZE][SIZE];
        partners = new ArrayList<>();

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                cityGrid[i][j] = '-';
            }
        }
    }

    // Validate coordinates
    public boolean isValidCoordinate(int x, int y) {
        return x >= 0 && x < SIZE && y >= 0 && y < SIZE;
    }

    // Add delivery partner
    public synchronized void addDeliveryPartner(DeliveryPartner partner) {

        if (partner == null ||
            !isValidCoordinate(partner.getX(), partner.getY())) {
            throw new IllegalArgumentException("Invalid partner or location");
        }

        if (!partners.contains(partner)) {
            partners.add(partner);
            cityGrid[partner.getX()][partner.getY()] = 'P';
        }
    }

    // Mark restaurant or customer
    public synchronized void markLocation(int x, int y, char marker) {

        if (!isValidCoordinate(x, y)) {
            throw new IllegalArgumentException("Invalid location");
        }

        if (marker != 'R' && marker != 'C') {
            throw new IllegalArgumentException("Use R or C as marker");
        }

        cityGrid[x][y] = marker;
    }

    // Find nearest available partner
    public synchronized DeliveryPartner findNearestAvailablePartner(
            int x, int y) {

        if (!isValidCoordinate(x, y)) {
            throw new IllegalArgumentException("Invalid location");
        }

        DeliveryPartner nearest = null;
        int minDistance = Integer.MAX_VALUE;

        for (DeliveryPartner partner : partners) {

            if (partner.isAvailable()) {

                int distance =
                    Math.abs(partner.getX() - x) +
                    Math.abs(partner.getY() - y);

                if (distance < minDistance) {
                    minDistance = distance;
                    nearest = partner;
                }
            }
        }

        return nearest;
    }

    // Assign nearest available partner
    
    // Find and assign nearest available partner
    public synchronized DeliveryPartner assignNearestPartner(
            int x, int y) throws NoPartnerAvailableException {

        DeliveryPartner partner =
            findNearestAvailablePartner(x, y);

        if (partner == null) {
            throw new NoPartnerAvailableException(
                "No delivery partner is currently available!"
            );
        }

        if (partner.assignToOrder()) {
            return partner;
        }

        throw new NoPartnerAvailableException(
            "Unable to assign a delivery partner!"
        );
    }


    // Release partner
    public synchronized void releasePartner(DeliveryPartner partner) {

        if (partner != null && partners.contains(partner)) {
            partner.release();
        }
    }

    // Update partner location
    public synchronized void updatePartnerLocation(
            DeliveryPartner partner, int x, int y) {

        if (partner == null || !partners.contains(partner)) {
            throw new IllegalArgumentException("Invalid partner");
        }

        if (!isValidCoordinate(x, y)) {
            throw new IllegalArgumentException("Invalid location");
        }

        int oldX = partner.getX();
        int oldY = partner.getY();

        partner.updateLocation(x, y);

        // Refresh old location
        boolean anotherPartnerPresent = false;

        for (DeliveryPartner p : partners) {
            if (p != partner &&
                p.getX() == oldX &&
                p.getY() == oldY) {
                anotherPartnerPresent = true;
                break;
            }
        }

        if (!anotherPartnerPresent) {
            cityGrid[oldX][oldY] = '-';
        }

        cityGrid[x][y] = 'P';
    }

    // Display city grid
    public synchronized void displayGrid() {

        System.out.println("\n15 x 15 City Grid\n");

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.print(cityGrid[i][j] + "  ");
            }
            System.out.println();
        }

        System.out.println("\nLegend:");
        System.out.println("P = Delivery Partner");
        System.out.println("R = Restaurant");
        System.out.println("C = Customer");
        System.out.println("- = Empty Location");
    }
}
