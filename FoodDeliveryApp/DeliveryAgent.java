package FoodDeliveryApp;

import java.util.List;

public class DeliveryAgent {
    private String agentID;
    private String name;
    private String phoneNumber;
    private String vehicleNumber;
    private boolean isAvailable;
    private List<Order> currentOrders;
    private List<Order> orderHistory;
}
