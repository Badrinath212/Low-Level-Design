package com.badri;

public class Product {
    private String productId;
    private String productName;
    private String productDescription;
    private double unitPrice;
    private String inventoryId;

    public Product(String productId, String productName, String productDescription, double unitPrice, String inventoryId) {
        this.productId = productId;
        this.productName = productName;
        this.productDescription = productDescription;
        this.unitPrice = unitPrice;
        this.inventoryId = inventoryId;
    }

    public void updateProductDescription(String newDescription) {
        this.productDescription = newDescription;
    }

    public void updateUnitPrice(double newUnitPrice) {
        if (newUnitPrice <= 0) {
            throw new IllegalArgumentException("Unit price cannot be negative or zero.");
        }
        this.unitPrice = newUnitPrice;
    }

    public String getProductId() {
        return productId;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public String getProductName() {
        return productName;
    }
}
