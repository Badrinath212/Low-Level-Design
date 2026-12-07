package FoodDeliveryApp;

import java.util.Objects;

public class Order {
    private String orderID;
    private Customer customer;
    private Restaurant restaurant;
    private Cart cart;
    private double totalAmount;
    private OrderStatus orderStatus;
    private PaymentStatus paymentStatus;
    private DeliveryAgent deliveryAgent;
    private String deliveryAddress;

    public Order(String orderID, Customer customer, Restaurant restaurant, Cart cart, double totalAmount, String deliveryAddress) {
        this.orderID = Objects.requireNonNull(orderID, "Order ID cannot be null");
        this.customer = Objects.requireNonNull(customer, "Customer cannot be null");
        this.restaurant = Objects.requireNonNull(restaurant, "Restaurant cannot be null");
        this.cart = Objects.requireNonNull(cart, "Cart cannot be null");
        this.totalAmount = totalAmount;
        this.deliveryAddress = Objects.requireNonNull(deliveryAddress, "Delivery address cannot be null");
        this.orderStatus = OrderStatus.PENDING;
        this.paymentStatus = PaymentStatus.PENDING;
    }

    public String getOrderID() {
        return orderID;
    }

    public synchronized OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public synchronized void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public synchronized PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public DeliveryAgent getDeliveryAgent() {
        return deliveryAgent;
    }

    public void setDeliveryAgent(DeliveryAgent deliveryAgent) {
        this.deliveryAgent = deliveryAgent;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String toString() {
        return "Order{" +
                "orderID='" + orderID + '\'' +
                ", customer=" + customer.getName() +
                ", restaurant=" + restaurant.getName() +
                ", totalAmount=" + totalAmount +
                ", orderStatus=" + orderStatus +
                ", paymentStatus=" + paymentStatus +
                ", deliveryAgent=" + (deliveryAgent != null ? deliveryAgent.getName() : "None") +
                ", deliveryAddress='" + deliveryAddress + '\'' +
                '}';
    }
}

