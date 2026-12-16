package com.badri;

public class InventoryItem {
    private String inventoryItemId;
    private Product product;
    private int reservedQuantity;
    private int availableQuantity;
    private int thresholdQuantity;

    public InventoryItem(String inventoryItemId, Product product, int reservedQuantity, int availableQuantity, int thresholdQuantity) {
        this.inventoryItemId = inventoryItemId;
        this.product = product;
        this.reservedQuantity = reservedQuantity;
        this.availableQuantity = availableQuantity;
        this.thresholdQuantity = thresholdQuantity;
    }

    public synchronized void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    public synchronized int getAvailableQuantity() {
        return availableQuantity;
    }

    public synchronized int getReservedQuantity() {
        return reservedQuantity;
    }

    public synchronized void setReservedQuantity(int reservedQuantity) {
        this.reservedQuantity = reservedQuantity;
    }

    public synchronized int getThresholdQuantity() {
        return thresholdQuantity;
    }

    public synchronized void setThresholdQuantity(int thresholdQuantity) {
        this.thresholdQuantity = thresholdQuantity;
    }

    public synchronized void updateProductDescription(String description) {
        product.updateProductDescription(description);
    }

    public synchronized void updateUnitPrice(double unitPrice) {
        product.updateUnitPrice(unitPrice);
    }

    public String getInventoryItemId() {
        return inventoryItemId;
    }

    public Product getProuct() {
        return product;
    }
}
