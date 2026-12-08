package FoodDeliveryApp;

import java.util.ArrayList;
import java.util.List;

public class DeliveryAgent {
    private String agentID;
    private String name;
    private String phoneNumber;
    private String vehicleNumber;
    private boolean isAvailable;
    private Order currentOrders;
    private List<Order> orderHistory;
    private String location;

    public DeliveryAgent(String agentID, String name, String phoneNumber, String vehicleNumber, String location) {
        this.agentID = agentID;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.vehicleNumber = vehicleNumber;
        this.isAvailable = true; // Initially, the delivery agent is available
        this.orderHistory = new ArrayList<>();
        this.location = location;
    }

    public synchronized boolean isAvailable() {
        return isAvailable;
    }

    public synchronized void setAvailable(boolean available) {
        isAvailable = available;
    }

    public synchronized void assignOrder(Order order) {
        if (isAvailable) {
            currentOrders = order;
            isAvailable = false;
        } else {
            throw new IllegalStateException("Delivery agent is not available to take new orders.");
        }
    }

    public String getLocation() {
        return location;
    }

    public String getName() {
        return name;
    }

    public boolean completeOrder() {
        if (currentOrders != null) {
            currentOrders.setOrderStatus(OrderStatus.DELIVERED);
            orderHistory.add(currentOrders);
            currentOrders = null;
            isAvailable = true; // Mark the agent as available after completing the order
            return true;
        }
        return false;
    }

    public Order getCurrentOrders() {
        return currentOrders;
    }

    public List<Order> getOrderHistory() {
        return orderHistory;
    }
}
