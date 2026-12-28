public interface PricingStrategy {

    double calculateDeliveryFee(double distanceKm);

    double calculatePartnerEarnings(double deliveryFee);

}