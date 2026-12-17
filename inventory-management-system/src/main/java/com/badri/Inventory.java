package com.badri;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {
    private String inventoryId;
    private String warehouseId;
    private List<InventoryItem> inventoryItems;
    private Map<String, Reservation> reserveMap;

    public Inventory(String inventoryId, String warehouseId, List<InventoryItem> inventoryItems) {
        this.inventoryId = inventoryId;
        this.warehouseId = warehouseId;
        this.inventoryItems = inventoryItems;
        this.reserveMap = new HashMap<>();
    }

    public synchronized boolean reserveQuantity(Reservation reservation, InventoryItem inventoryItem, int quantity) {
        if (inventoryItem.getAvailableQuantity() >= quantity) {
            inventoryItem.setAvailableQuantity(inventoryItem.getAvailableQuantity() - quantity);
            inventoryItem.setReservedQuantity(inventoryItem.getReservedQuantity() + quantity);
            reserveMap.put(reservation.getOrderId(), reservation);
            return true;
        }
        return false;
    }

    public List<InventoryItem> getInventoryItems() {
        List<InventoryItem> copy = new ArrayList<>();
        for (InventoryItem item : inventoryItems) {
            copy.add(item);
        }
        return Collections.unmodifiableList(inventoryItems);
    }

    public void addInventoryItem(InventoryItem inventoryItem) {
        for (InventoryItem item : inventoryItems) {
            if (item.getInventoryItemId().equals(inventoryItem.getInventoryItemId())) {
                throw new IllegalArgumentException("Item already present in inventory. please update the quantity");
            }
        }
        inventoryItems.add(inventoryItem);
    }

    public void removeInventoryItem(InventoryItem inventoryItem) {
        if (!inventoryItems.contains(inventoryItem)) {
            throw new IllegalArgumentException("Inventory item does not exist in the inventory.");
        }
        inventoryItems.remove(inventoryItem);
    }

    public synchronized void updateAvailableQuantity(InventoryItem inventoryItem, int newAvailableQuantity) {
        if (newAvailableQuantity <= 0) {
            throw new IllegalArgumentException("Available quantity cannot be negative or zero.");
        }
        if (!inventoryItems.contains(inventoryItem)) {
            throw new IllegalArgumentException("Inventory item does not exist in the inventory.");
        }
        inventoryItem.setAvailableQuantity(newAvailableQuantity + inventoryItem.getAvailableQuantity());
    }

    public synchronized void updateThresholdQuantity(InventoryItem inventoryItem, int newThresholdQuantity) {
        if (newThresholdQuantity <= 0) {
            throw new IllegalArgumentException("Threshold quantity cannot be negative or zero.");
        }
        if (!inventoryItems.contains(inventoryItem)) {
            throw new IllegalArgumentException("Inventory item does not exist in the inventory.");
        }
        inventoryItem.setThresholdQuantity(newThresholdQuantity);
    }

    public synchronized void updateReservedQuantity(InventoryItem inventoryItem, int newReservedQuantity) {
        if (newReservedQuantity <= 0) {
            throw new IllegalArgumentException("Reserved quantity cannot be negative or zero.");
        }
        if (!inventoryItems.contains(inventoryItem)) {
            throw new IllegalArgumentException("Inventory item does not exist in the inventory.");
        }
        inventoryItem.setReservedQuantity(newReservedQuantity + inventoryItem.getReservedQuantity());
    }

    public String getInventoryId() {
        return inventoryId;
    }
}
