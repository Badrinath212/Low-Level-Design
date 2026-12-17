package com.badri;

public class CartItemDto {
    private String inventoryId;
    private String name;
    private double unitPrice;
    private int availableQuantity;

    public CartItemDto(String inventoryId, String name, double unitPrice, int availableQuantity) {
        this.inventoryId = inventoryId;
        this.name = name;
        this.unitPrice = unitPrice;
        this.availableQuantity = availableQuantity;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }
}
