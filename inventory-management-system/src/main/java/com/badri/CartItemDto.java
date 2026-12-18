package com.badri;

public class CartItemDto {
    private String inventoryId;
    private String name;
    private double unitPrice;
    private int availableQuantity;
    private String productId;

    public CartItemDto(String inventoryId, String name, double unitPrice, int availableQuantity, String productId) {
        this.inventoryId = inventoryId;
        this.name = name;
        this.unitPrice = unitPrice;
        this.availableQuantity = availableQuantity;
        this.productId = productId;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    public String getInventoryId() {
        return inventoryId;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public String getProductName() {
        return name;
    }

    public String getProductId() {
        return productId;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }
}
