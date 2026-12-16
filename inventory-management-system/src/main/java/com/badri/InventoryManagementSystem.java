package com.badri;

import java.util.List;

public class InventoryManagementSystem {
    private List<Warehouse> warehouses;
    private List<Customer> customers;
    private List<Admin> admins;

    private boolean checkProductAvailability(String productId) {
        for (Warehouse warehouse : warehouses) {
            Inventory inventory = warehouse.getInventory();
            for (InventoryItem inventoryItem : inventory.getInventoryItems()) {
                if (inventoryItem.getProuct().getProductId().equals(productId) && inventoryItem.getAvailableQuantity() > 0) {
                    return true;
                } 
            }
        }
        return false;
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

    private void addCustomer(Customer customer) {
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

    private void addAdmin(Admin admin) {
        if (admin == null) {
            throw new IllegalArgumentException("Admin must not null");
        }
        for (Admin user : admins) {
            if (user.getEmailId().equals(admin.getEmailId())) {
                throw new RuntimeException("Admin already there. Please login");
            }
        }
    }
}
