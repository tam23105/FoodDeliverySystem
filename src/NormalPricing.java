public class NormalPricing implements PricingStrategy {

    private static final double BASE_CHARGE = 20.0;
    private static final double PER_KM_CHARGE = 8.0;
    private static final double PARTNER_SHARE = 0.80;

    @Override
    public double calculateDeliveryFee(double distanceKm) {

        if (distanceKm < 0) {
            throw new IllegalArgumentException(
                "Distance cannot be negative."
            );
        }

        return BASE_CHARGE + (distanceKm * PER_KM_CHARGE);
    }

    @Override
    public double calculatePartnerEarnings(double deliveryFee) {

        if (deliveryFee < 0) {
            throw new IllegalArgumentException(
                "Delivery fee cannot be negative."
            );
        }

        return deliveryFee * PARTNER_SHARE;
    }
}