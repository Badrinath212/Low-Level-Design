package FoodDeliveryApp;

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
}
