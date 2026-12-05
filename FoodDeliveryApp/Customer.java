package FoodDeliveryApp;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String customerID;
    private String name;
    private String email;
    private String phoneNumber;
    private List<Order> currentOrders;
    private List<Order> orderHistory;
    private Cart cart;
    private String address;

    public Customer(String customerID, String name, String email, String phoneNumber, String address) {
        this.customerID = customerID;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.currentOrders = new ArrayList<>();
        this.orderHistory = new ArrayList<>();
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public String getAddress() {
        return address;
    }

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

    public Restaurant getSelectedRestaurant() {
        if (cart != null) {
            return cart.getCustomer().getSelectedRestaurant();
        }
        return null;
    }

    public Cart getCart() {
        return cart;
    }
}
