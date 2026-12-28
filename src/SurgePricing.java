public class SurgePricing implements PricingStrategy {

    private static final double BASE_CHARGE = 20.0;
    private static final double PER_KM_CHARGE = 8.0;
    private static final double SURGE_MULTIPLIER = 1.5;
    private static final double PARTNER_SHARE = 0.80;

    private boolean raining;
    private boolean peakHour;

    public SurgePricing(boolean raining, boolean peakHour) {
        this.raining = raining;
        this.peakHour = peakHour;
    }

    @Override
    public double calculateDeliveryFee(double distanceKm) {

        if (distanceKm < 0) {
            throw new IllegalArgumentException(
                "Distance cannot be negative."
            );
        }

        double normalFee =
            BASE_CHARGE + (distanceKm * PER_KM_CHARGE);

        if (raining || peakHour) {
            return normalFee * SURGE_MULTIPLIER;
        }

        return normalFee;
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