package com.badri;

public class Product {
    private String productId;
    private String productName;
    private String productDescription;
    private double unitPrice;
    private String inventoryId;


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
}
