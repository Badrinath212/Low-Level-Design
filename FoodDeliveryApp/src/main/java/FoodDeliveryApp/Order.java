package FoodDeliveryApp;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Order {
    private final String orderID;
    private final Customer customer;
    private final Restaurant restaurant;
    private final Map<CartItem, Integer> items;
    private final double totalAmount;
    private OrderStatus orderStatus;
    private PaymentStatus paymentStatus;
    private DeliveryAgent deliveryAgent;
    private final String deliveryAddress;

    public Order(String orderID, Customer customer, Restaurant restaurant, Map<CartItem, Integer> items, String deliveryAddress) {
        this.orderID = Objects.requireNonNull(orderID, "Order ID cannot be null");
        this.customer = Objects.requireNonNull(customer, "Customer cannot be null");
        this.restaurant = Objects.requireNonNull(restaurant, "Restaurant cannot be null");
        Objects.requireNonNull(this.restaurant.getRestaurantID(), "Restaurant ID cannot be null");
        Objects.requireNonNull(items, "Order items cannot be null");
        Map<CartItem, Integer> itemSnapshot = new HashMap<>();
        double calculatedTotal = 0.0;
        for (Map.Entry<CartItem, Integer> entry : items.entrySet()) {
            CartItem item = Objects.requireNonNull(entry.getKey(), "Order item cannot be null");
            Integer quantity = Objects.requireNonNull(entry.getValue(), "Order item quantity cannot be null");
            if (quantity <= 0) {
                throw new IllegalArgumentException("Order item quantity must be greater than zero.");
            }
            Restaurant itemRestaurant = Objects.requireNonNull(
                    Objects.requireNonNull(item.getMenu(), "Order item menu cannot be null").getRestaurant(),
                    "Order item restaurant cannot be null");
            if (!this.restaurant.getRestaurantID().equals(itemRestaurant.getRestaurantID())) {
                throw new IllegalArgumentException("All order items must belong to the order restaurant.");
            }
            itemSnapshot.put(item, quantity);
            calculatedTotal += item.getUnitPrice() * quantity;
        }
        if (itemSnapshot.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item.");
        }
        this.items = Collections.unmodifiableMap(itemSnapshot);
        if (!Double.isFinite(calculatedTotal)) {
            throw new IllegalArgumentException("Calculated order total must be finite.");
        }
        this.totalAmount = calculatedTotal;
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

    public Map<CartItem, Integer> getItems() {
        return items;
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

