package FoodDeliveryApp;

public interface Payment {
    public boolean processPayment(Order order);
    public boolean refundPayment(Order order);
}
