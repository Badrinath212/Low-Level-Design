package com.badri;

public class CartItem {
    public String cartItemId;
    public String inventoryId;
    public double unitPrice;
    public String name;
    public String productId;

    public CartItem(String cartItemId, String inventoryId, double unitPrice, String name, String productId) {
        this.cartItemId = cartItemId;
        this.inventoryId = inventoryId;
        this.unitPrice = unitPrice;
        this.name = name;
        this.productId = productId;
    }

    public String getCartItemId() {
        return cartItemId;
    }

    public String getInventoryId() {
        return inventoryId;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public String getProductId() {
        return productId;
    }
}
