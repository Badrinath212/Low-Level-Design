package FoodDeliveryApp;

public class Order {
    private String orderID;
    private Customer customer;
    private Restaurant restaurant;
    private Cart cart;
    private double totalAmount;
    private OrderStatus orderStatus;
    private PaymentStatus paymentStatus;

    public String getOrderID() {
        return orderID;
    }

    public synchronized OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public synchronized void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }
}
