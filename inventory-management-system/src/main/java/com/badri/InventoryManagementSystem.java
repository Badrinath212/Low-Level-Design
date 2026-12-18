package com.badri;

import java.time.Instant;
import java.util.ArrayList;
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

    private synchronized void placeOrder(Customer customer) {
        Map<CartItem, Integer> items = checkOut(customer);
        double totalCost = customer.getCart().getTotalCost();
        String inventoryId = null;
        List<OrderItem> orderItems = new ArrayList<>();
        for (Map.Entry<CartItem, Integer> entry : items.entrySet()) {
            if (inventoryId == null) {
                inventoryId = entry.getKey().getInventoryId();
            }
            orderItems.add(new OrderItem(UUID.randomUUID().toString(), entry.getKey().getProductId(), entry.getValue(), entry.getKey().getUnitPrice(), entry.getKey().getUnitPrice() * entry.getValue()));
        }
        Order order = new Order("c1-order-01", customer.getCustomerId(), orderItems);
        Reservation reservation = new Reservation(UUID.randomUUID().toString(), order.getCustomerId(), order.getOrderId());
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getInventory().getInventoryId().equals(inventoryId)) {
                warehouse.getInventory().reserveQuantity(reservation, null, 0)
            }
        }
    }

    private synchronized Map<CartItem, Integer> checkOut(Customer customer) {
        Map<CartItem, Integer> items = customer.getCart().getCartItems();
        return items;
    }

    private boolean addItemToUserCart(Customer customer, int requiredQuantity, String productId) {
        if (requiredQuantity <= 0) {
            throw new IllegalArgumentException("required quantity must be greater than zero");
        }
        Cart cart = customer.getCart();
        CartItemDto response = checkProductAvailability(productId);
        if (response == null) return false;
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
    }

    private synchronized void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }
}
