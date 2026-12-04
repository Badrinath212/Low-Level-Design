package FoodDeliveryApp;

import java.util.ArrayList;
import java.util.List;

public class FoodDeliverySystem {
    private List<Restaurant> restaurants;
    private List<Customer> customers;
    private List<DeliveryAgent> deliveryAgents;
    private Payment paymentProcessor;

    public boolean makePayment(Order order) {
        return paymentProcessor.processPayment(order);
    }

    public boolean initiateRefund(Order order) {
        return paymentProcessor.refundPayment(order);
    }

    private boolean cancelOrderByCustomer(String customerID, String orderID) {
        for (Customer customer : customers) {
            if (customer.getCustomerID().equals(customerID)) {
                return customer.cancelOrder(orderID);
            }
        }
        return false;
    }

    private boolean cancelOrderByRestaurant(String restaurantID, String orderID) {
        for (Restaurant restaurant : restaurants) {
            if (restaurant.getRestaurantID().equals(restaurantID)) {
                restaurant.cancelOrder(orderID);
                return true;
            }
        }
        return false;
    }

    private OrderStatus checkCurrentOrderStatus(String orderID, String customerID) {
        for (Customer customer : customers) {
            if (customer.getCustomerID().equals(customerID)) {
                for (Order order : customer.getCurrentOrders()) {
                    if (order.getOrderID().equals(orderID)) {
                        return order.getOrderStatus();
                    }
                }
            }
        }
        return null;
    }

    private Menu getMenu(String restaurantID) {
        for (Restaurant restaurant : restaurants) {
            if (restaurant.getRestaurantID().equals(restaurantID)) {
                return restaurant.getMenu();
            }
        }
        return null;
    }

    private List<Restaurant> getRestaurants(String address) {
        List<Restaurant> nearbyRestaurants = new ArrayList<>();
        for (Restaurant restaurant : restaurants) {
            if (restaurant.getAddress().equals(address)) {
                nearbyRestaurants.add(restaurant);
            }
        }
        return nearbyRestaurants;
    }

    private synchronized void addRestaurant(Restaurant restaurant) {
        restaurants.add(restaurant);
    }
    private synchronized void addCustomer(Customer customer) {
        customers.add(customer);
    }
    private synchronized void addDeliveryAgent(DeliveryAgent agent) {
        deliveryAgents.add(agent);
    }
    private synchronized void removeRestaurant(Restaurant restaurant) {
        restaurants.remove(restaurant);
    }
    private synchronized void removeCustomer(Customer customer) {
        customers.remove(customer);
    }
    private synchronized void removeDeliveryAgent(DeliveryAgent agent) {
        deliveryAgents.remove(agent);
    }
}
