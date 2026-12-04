package FoodDeliveryApp;

import java.util.List;

public class Customer {
    private String customerID;
    private String name;
    private String email;
    private String phoneNumber;
    private List<Order> currentOrders;
    private List<Order> orderHistory;
    private Cart cart;

    public String getCustomerID() {
        return customerID;
    }

    public List<Order> getCurrentOrders() {
        return currentOrders;
    }

    public boolean cancelOrder(String orderID) {
        for (Order order : currentOrders) {
            if (order.getOrderID().equals(orderID)) {
                order.setOrderStatus(OrderStatus.CANCELLED);
                currentOrders.remove(order);
                orderHistory.add(order);
                return true;
            }
        }
        throw new IllegalArgumentException("Order with ID " + orderID + " not found in current orders.");
    }
}
