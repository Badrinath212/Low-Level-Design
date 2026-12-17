package com.badri;

public class CartItem {
    public String cartItemId;
    public String inventoryId;
    public double unitPrice;
    public String name;

    public CartItem(String cartItemId, String inventoryId, double unitPrice, String name) {
        this.cartItemId = cartItemId;
        this.inventoryId = inventoryId;
        this.unitPrice = unitPrice;
        this.name = name;
    }

    public String getCartItemId() {
        return cartItemId;
    }

    public String getInventoryId() {
        return inventoryId;
    }
}
