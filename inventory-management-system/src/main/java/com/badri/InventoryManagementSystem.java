package com.badri;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class InventoryManagementSystem {
    private List<Warehouse> warehouses;
    private List<Customer> customers;
    private List<Admin> admins;

    public InventoryManagementSystem() {
        this.warehouses = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.admins = new ArrayList<>();
    }

    public static void main(String[] args) {
        InventoryManagementSystem system = new InventoryManagementSystem();

        // adding sample data for warehouses, customers and admins
        Admin admin1 = new Admin("Admin-01", "Badri", "badri@gmail.com", "1234567890");
        Admin admin2 = new Admin("Admin-02", "Nani", "nani@gmail.com", "1234567890");
        system.addAdmin(admin1);
        system.addAdmin(admin2);

        Customer customer1 = new Customer("Customer-01", "Seshu", "seshu@gmail.com", "1234567890");
        Customer customer2 = new Customer("Customer-02", "Jagadeesh", "jagadeesh@gmail.com", "1234567890");
        system.addCustomer(customer1);
        system.addCustomer(customer2);

        Product product1 = new Product("product-01", "chicken", "Fresh Boneless Chicken of 250grams", 240.0, "inventory-01");
        Inventory inventory01 = new Inventory("inventory-01", "ware-01", 
                                                    List.of(
                                                        new InventoryItem("item_I01-01", product1, 0, 4, 1)
                                                    ));
        Warehouse warehouse = new Warehouse("ware-01", "wharehouse", "whitefield", "1234567890", inventory01);
        system.addWarehouse(warehouse);
        
        // simulating the customer
        customer1.setCart();
        boolean response = system.addItemToUserCart(customer1, 2, "product-01");
        System.out.println("Cart response: " + response); 
    }

    public Order placeOrder(Customer customer) {
        if (customer == null || customer.getCart() == null) {
            throw new IllegalArgumentException("Customer must have a cart.");
        }

        Cart cart = customer.getCart();
        synchronized (cart) {
            Order order = placeOrderFromCart(customer, cart.getCartItems());
            cart.clearItems();
            return order;
        }
    }

    private Order placeOrderFromCart(Customer customer, Map<CartItem, Integer> items) {
        if (items.isEmpty()) {
            throw new IllegalStateException("Cannot place an order with an empty cart.");
        }

        String inventoryId = null;
        Map<String, Integer> quantitiesByProductId = new HashMap<>();
        List<OrderItem> orderItems = new ArrayList<>();
        for (Map.Entry<CartItem, Integer> entry : items.entrySet()) {
            if (inventoryId == null) {
                inventoryId = entry.getKey().getInventoryId();
            } else if (!inventoryId.equals(entry.getKey().getInventoryId())) {
                throw new IllegalStateException("All cart items must belong to the same warehouse inventory.");
            }
            CartItem cartItem = entry.getKey();
            int quantity = entry.getValue();
            quantitiesByProductId.merge(cartItem.getProductId(), quantity, Integer::sum);
            orderItems.add(new OrderItem(UUID.randomUUID().toString(), cartItem.getProductId(), quantity,
                    cartItem.getUnitPrice(), cartItem.getUnitPrice() * quantity));
        }

        Inventory inventory = findInventory(inventoryId);
        if (inventory == null) {
            throw new IllegalStateException("The cart inventory no longer exists.");
        }

        String orderId = UUID.randomUUID().toString();
        Reservation reservation = new Reservation(UUID.randomUUID().toString(), customer.getCustomerId(), orderId);
        if (!inventory.reserveQuantities(reservation, quantitiesByProductId)) {
            throw new IllegalStateException("Insufficient stock to place the order.");
        }

        return new Order(orderId, customer.getCustomerId(), orderItems, reservation);
    }

    private boolean addItemToUserCart(Customer customer, int requiredQuantity, String productId) {
        if (requiredQuantity <= 0) {
            throw new IllegalArgumentException("required quantity must be greater than zero");
        }
        Cart cart = customer.getCart();
        if (cart == null) {
            throw new IllegalStateException("Customer does not have a cart.");
        }
        CartItemDto response = checkProductAvailability(productId);
        if (response == null || response.getAvailableQuantity() < requiredQuantity) return false;
        CartItem cartItem = new CartItem("c1-01", response.getInventoryId(), response.getUnitPrice(), response.getProductName(), response.getProductId());
        cart.addItemToCart(cartItem, requiredQuantity);
        return true;
    }

    private CartItemDto checkProductAvailability(String productId) {
        for (Warehouse warehouse : warehouses) {
            Inventory inventory = warehouse.getInventory();
            for (InventoryItem inventoryItem : inventory.getInventoryItems()) {
                if (inventoryItem.getProuct().getProductId().equals(productId)) {
                    return new CartItemDto(inventory.getInventoryId(), inventoryItem.getProuct().getProductName(), inventoryItem.getProuct().getUnitPrice(), inventoryItem.getAvailableQuantity(), productId);
                } 
            }
        }
        return null;
    }

    private Inventory findInventory(String inventoryId) {
        for (Warehouse warehouse : warehouses) {
            Inventory inventory = warehouse.getInventory();
            if (inventory.getInventoryId().equals(inventoryId)) {
                return inventory;
            }
        }
        return null;
    }

    private void updateAvailableQuantity(String adminId, String warehouseId, InventoryItem inventoryItem, int quantity) {
        if (!isValidAdmin(adminId)) {
            throw new RuntimeException("Invalid admin");
        }

        Warehouse warehouse = null;
        for (Warehouse itr : warehouses) {
            if (itr.getWarehouseId().equals(warehouseId)) {
                warehouse = itr;
                break;
            }
        }
        if (warehouse == null) {
            throw new RuntimeException("Warehouse not exist");
        }

        Inventory inventory = warehouse.getInventory();
        inventory.updateAvailableQuantity(inventoryItem, quantity);
    }

    private boolean isValidAdmin(String adminId) {
        for (Admin admin : admins) {
            if (admin.getAdminId().equals(adminId)) return true;
        }
        return false;
    }

    private void addProduct(String adminId, String warehouseId, InventoryItem inventoryItem) {
        if (!isValidAdmin(adminId)) {
            throw new RuntimeException("Invalid admin");
        }

        Warehouse warehouse = null;
        for (Warehouse itr : warehouses) {
            if (itr.getWarehouseId().equals(warehouseId)) {
                warehouse = itr;
                break;
            }
        }
        if (warehouse == null) {
            throw new RuntimeException("Warehouse not exist");
        }

        Inventory inventory = warehouse.getInventory();
        inventory.addInventoryItem(inventoryItem);

    }

    private synchronized void addCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer must not null");
        }
        for (Customer user : customers) {
            if (user.getEmailId().equals(customer.getEmailId())) {
                throw new RuntimeException("Customer already there. Please login");
            }
        }
        customers.add(customer);
    }

    private synchronized void addAdmin(Admin admin) {
        if (admin == null) {
            throw new IllegalArgumentException("Admin must not null");
        }
        for (Admin user : admins) {
            if (user.getEmailId().equals(admin.getEmailId())) {
                throw new RuntimeException("Admin already there. Please login");
            }
        }
        admins.add(admin);
    }

    private synchronized void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }
}
