package com.badri;

public class Warehouse {
    private String warehouseId;
    private String warehouseName;
    private String location;
    private String contactNumber;
    private Inventory inventory;

    public Warehouse(String warehouseId, String warehouseName, String location, String contactNumber, Inventory inventory) {
        this.warehouseId = warehouseId;
        this.warehouseName = warehouseName;
        this.location = location;
        this.contactNumber = contactNumber;
        this.inventory = inventory;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public String getWarehouseId() {
        return warehouseId;
    }

    public void addItemToInventory(InventoryItem inventoryItem) {
        inventory.addInventoryItem(inventoryItem);
    }

    public void removeInventoryItem(InventoryItem inventoryItem) {
        inventory.removeInventoryItem(inventoryItem);
    }

    public void updateAvailableQuantity(InventoryItem inventoryItem, int quantity) {
        inventory.updateAvailableQuantity(inventoryItem, quantity);
    }

    public void updateThresholdQuantity(InventoryItem inventoryItem, int quantity) {
        inventory.updateThresholdQuantity(inventoryItem, quantity);
    }

    public void updateReservedQuantity(InventoryItem inventoryItem, int quantity) {
        inventory.updateReservedQuantity(inventoryItem, quantity);
    }
}
