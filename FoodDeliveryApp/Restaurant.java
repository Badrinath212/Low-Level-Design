package FoodDeliveryApp;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    private String restaurantID;
    private String name;
    private String address;
    private String phoneNumber;
    private String email;
    private Menu menu;
    private List<Order> currentOrders;
    private List<Order> orderHistory;


    public Restaurant(String restaurantID, String name, String address, String phoneNumber, String email, Menu menu) {
        this.restaurantID = restaurantID;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.menu = menu;
        this.currentOrders = new ArrayList<>();
        this.orderHistory = new ArrayList<>();
    }

    public String getAddress() {
        return address;
    }

    public String getRestaurantID() {
        return restaurantID;
    }

    public Menu getMenu() {
        return menu;
    }
    
    public void addItemToMenu(Item item) {
        menu.addItem(item);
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


    public String toString() {
        return "Restaurant{" +
                "restaurantID='" + restaurantID + '\'' +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    public String getName() {
        return name;
    }
}
