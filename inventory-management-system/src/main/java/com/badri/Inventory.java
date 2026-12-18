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
        this.inventoryItems = new ArrayList<>(inventoryItems);
        this.reserveMap = new HashMap<>();
    }

    public synchronized boolean reserveQuantities(Reservation reservation, Map<String, Integer> quantitiesByProductId) {
        if (reservation == null || quantitiesByProductId == null || quantitiesByProductId.isEmpty()) {
            throw new IllegalArgumentException("Reservation and product quantities are required.");
        }
        if (reserveMap.containsKey(reservation.getOrderId())) {
            throw new IllegalArgumentException("A reservation already exists for this order.");
        }

        Map<InventoryItem, Integer> itemsToReserve = new HashMap<>();
        for (Map.Entry<String, Integer> entry : quantitiesByProductId.entrySet()) {
            String productId = entry.getKey();
            Integer quantity = entry.getValue();
            if (productId == null || quantity == null || quantity <= 0) {
                throw new IllegalArgumentException("Product IDs and quantities must be valid and positive.");
            }

            InventoryItem inventoryItem = findItemByProductId(productId);
            if (inventoryItem == null || inventoryItem.getAvailableQuantity() < quantity) {
                return false;
            }
            itemsToReserve.put(inventoryItem, quantity);
        }

        for (Map.Entry<InventoryItem, Integer> entry : itemsToReserve.entrySet()) {
            InventoryItem item = entry.getKey();
            int quantity = entry.getValue();
            item.setAvailableQuantity(item.getAvailableQuantity() - quantity);
            item.setReservedQuantity(item.getReservedQuantity() + quantity);
        }
        reservation.recordReservedQuantities(quantitiesByProductId);
        reserveMap.put(reservation.getOrderId(), reservation);
        return true;
    }

    public synchronized List<InventoryItem> getInventoryItems() {
        return Collections.unmodifiableList(new ArrayList<>(inventoryItems));
    }

    public synchronized void addInventoryItem(InventoryItem inventoryItem) {
        for (InventoryItem item : inventoryItems) {
            if (item.getInventoryItemId().equals(inventoryItem.getInventoryItemId())) {
                throw new IllegalArgumentException("Item already present in inventory. please update the quantity");
            }
            if (item.getProuct().getProductId().equals(inventoryItem.getProuct().getProductId())) {
                throw new IllegalArgumentException("Product already present in inventory.");
            }
        }
        inventoryItems.add(inventoryItem);
    }

    public synchronized void removeInventoryItem(InventoryItem inventoryItem) {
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

    private InventoryItem findItemByProductId(String productId) {
        for (InventoryItem item : inventoryItems) {
            if (item.getProuct().getProductId().equals(productId)) {
                return item;
            }
        }
        return null;
    }
}
