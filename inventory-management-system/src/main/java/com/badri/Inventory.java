package com.badri;

import java.util.List;

public class Inventory {
    private String inventoryId;
    private String warehouseId;
    private List<InventoryItem> inventoryItems;

    private void addInventoryItem(InventoryItem inventoryItem) {
        inventoryItems.add(inventoryItem);
    }

    private void removeInventoryItem(InventoryItem inventoryItem) {
        if (!inventoryItems.contains(inventoryItem)) {
            throw new IllegalArgumentException("Inventory item does not exist in the inventory.");
        }
        inventoryItems.remove(inventoryItem);
    }

    private synchronized void updateAvailableQuantity(InventoryItem inventoryItem, int newAvailableQuantity) {
        if (newAvailableQuantity <= 0) {
            throw new IllegalArgumentException("Available quantity cannot be negative or zero.");
        }
        if (!inventoryItems.contains(inventoryItem)) {
            throw new IllegalArgumentException("Inventory item does not exist in the inventory.");
        }
        inventoryItem.setAvailableQuantity(newAvailableQuantity + inventoryItem.getAvailableQuantity());
    }

    private synchronized void updateThresholdQuantity(InventoryItem inventoryItem, int newThresholdQuantity) {
        if (newThresholdQuantity <= 0) {
            throw new IllegalArgumentException("Threshold quantity cannot be negative or zero.");
        }
        if (!inventoryItems.contains(inventoryItem)) {
            throw new IllegalArgumentException("Inventory item does not exist in the inventory.");
        }
        inventoryItem.setThresholdQuantity(newThresholdQuantity);
    }

    private synchronized void updateReservedQuantity(InventoryItem inventoryItem, int newReservedQuantity) {
        if (newReservedQuantity <= 0) {
            throw new IllegalArgumentException("Reserved quantity cannot be negative or zero.");
        }
        if (!inventoryItems.contains(inventoryItem)) {
            throw new IllegalArgumentException("Inventory item does not exist in the inventory.");
        }
        inventoryItem.setReservedQuantity(newReservedQuantity + inventoryItem.getReservedQuantity());
    }
}
