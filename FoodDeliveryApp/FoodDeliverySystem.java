package FoodDeliveryApp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public class FoodDeliverySystem {
    private List<Restaurant> restaurants;
    private List<Customer> customers;
    private List<DeliveryAgent> deliveryAgents;
    private Payment paymentProcessor;

    public FoodDeliverySystem(Payment paymentProcessor) {
        this.restaurants = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.deliveryAgents = new ArrayList<>();
        this.paymentProcessor = paymentProcessor;
    }

    public static void main(String[] args) {
        Payment paymentProcessor = new HDFCPaymentService();
        FoodDeliverySystem system = new FoodDeliverySystem(paymentProcessor);
        addSampleData(system);

        // Example usage
        Customer customer = system.customers.get(0);
        Restaurant restaurant = system.restaurants.get(0);
        Cart cart = new Cart(UUID.randomUUID().toString(), customer, new HashMap<>());
        cart.addItem(new CartItem("I001", "Spaghetti Bolognese", "Delicious pasta with meat sauce", 12.99, 1, ItemStatus.AVAILABLE, FoodType.NON_VEG, restaurant.getMenu()), 2);
        customer.setCart(cart);
        System.out.println(customer.getName() + " has added items to the cart from " + restaurant.toString());
        Order order = system.placeOrder(customer);
        System.out.println("Order placed with ID: " + order.getOrderID() + ", Status: " + order.getOrderStatus() + ", customer: " + customer.getName() + ", restaurant: " + restaurant.toString());
        DeliveryAgent assignedAgent = system.assignDeliveryAgent(order);
        system.completeOrder(assignedAgent);
        System.out.println("Order completed with ID: " + order.getOrderID() + ", Status: " + order.getOrderStatus());
    }

    public static void addSampleData(FoodDeliverySystem system) {
        // Sample Restaurants
        Restaurant restaurant1 = new Restaurant("R001", "Pasta Palace", "123 Main St", "555-0123", "pasta@example.com", new Menu("M001", null, new ArrayList<>()));
        Restaurant restaurant2 = new Restaurant("R002", "Sushi Central", "456 Elm St", "555-0456", "sushi@example.com", new Menu("M002", null, new ArrayList<>()));
        restaurant1.getMenu().setRestaurant(restaurant1);
        restaurant2.getMenu().setRestaurant(restaurant2);
        system.addRestaurant(restaurant1);
        system.addRestaurant(restaurant2);
        restaurant1.addItemToMenu(new Item("I001", "Spaghetti Bolognese", "Delicious pasta with meat sauce", 12.99, restaurant1.getMenu(), 1, ItemStatus.AVAILABLE, FoodType.NON_VEG));
        restaurant1.addItemToMenu(new Item("I002", "Fettuccine Alfredo", "Creamy pasta with cheese", 11.99, restaurant1.getMenu(), 1, ItemStatus.AVAILABLE, FoodType.VEG));
        restaurant2.addItemToMenu(new Item("I003", "California Roll", "Fresh sushi roll with avocado and cucumber", 8.99, restaurant2.getMenu(), 1, ItemStatus.AVAILABLE, FoodType.NON_VEG));
        restaurant2.addItemToMenu(new Item("I004", "Vegetable Tempura", "Crispy fried vegetables", 7.99, restaurant2.getMenu(), 1, ItemStatus.AVAILABLE, FoodType.VEG));

        // Sample Customers
        Customer customer1 = new Customer("C001", "Alice", "alice@example.com", "555-0789", "789 Oak St");
        Customer customer2 = new Customer("C002", "Bob", "bob@example.com", "555-0123", "321 Pine St");
        system.addCustomer(customer1);
        system.addCustomer(customer2);

        // Sample Delivery Agents
        DeliveryAgent agent1 = new DeliveryAgent("D001", "Charlie", "555-1234", "XYZ-123", "123 Main St");
        DeliveryAgent agent2 = new DeliveryAgent("D002", "Dave", "555-5678", "ABC-456", "456 Elm St");
        system.addDeliveryAgent(agent1);    
        system.addDeliveryAgent(agent2);
    }

    private boolean completeOrder(DeliveryAgent agent) {
        if (agent.completeOrder()) {
            Order completedOrder = agent.getOrderHistory().get(agent.getOrderHistory().size() - 1);
            Customer customer = completedOrder.getCustomer();
            customer.getCurrentOrders().remove(completedOrder);
            customer.getOrderHistory().add(completedOrder);
            return true;
        }
        return false;
    }

    private DeliveryAgent assignDeliveryAgent(Order order) {
        for (DeliveryAgent agent : deliveryAgents) {
            System.out.println("Checking agent: " + agent.getName() + " at location: " + agent.getLocation() + " for order delivery address: " + order.getDeliveryAddress());
            // I simulated using the string address for location matching. In a real-world scenario, you would use geolocation data.
            if (agent.isAvailable()) {
                agent.assignOrder(order);
                order.setDeliveryAgent(agent);
                order.setOrderStatus(OrderStatus.OUT_FOR_DELIVERY);
                return agent;
            }
        }
        throw new RuntimeException("No available delivery agents to assign for order ID: " + order.getOrderID());
    }

    private Order placeOrder(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }
        Cart cart = customer.getCart();
        if (cart == null || cart.getItems().isEmpty()) {
            throw new IllegalArgumentException("Cart is empty or not initialized.");
        }
        Order order = checkOut(cart);
        if (makePayment(order)) {
            customer.getCurrentOrders().add(order);
            order.setPaymentStatus(PaymentStatus.COMPLETED);
            order.setOrderStatus(OrderStatus.CONFIRMED);
            return order;
        } else {
            throw new RuntimeException("Payment failed for order ID: " + order.getOrderID());
        }
    }    

    private Order checkOut(Cart cart) {
        Customer customer = cart.getCustomer();
        double totalAmount = 0.0;
        for (CartItem cartItem : cart.getItems().keySet()) {
            totalAmount += cartItem.getUnitPrice() * cart.getItems().get(cartItem);
        }
        Order order = new Order(UUID.randomUUID().toString(), cart.getCustomer(), cart.getCustomer().getSelectedRestaurant(), cart, totalAmount, customer.getAddress());
        return order;
    }

    private boolean makePayment(Order order) {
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
