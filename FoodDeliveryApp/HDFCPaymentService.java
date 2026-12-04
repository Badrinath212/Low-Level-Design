package FoodDeliveryApp;

public class HDFCPaymentService implements Payment {
    @Override
    public boolean processPayment(Order order) {
        // Implementation for processing HDFC payment
        return true;
    }

    @Override
    public boolean refundPayment(Order order) {
        // Implementation for refunding HDFC payment
        return true;
    }
}
