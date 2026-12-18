package com.badri;

public class OrderItem {
    private String orderItemId;
    private String productId;
    private int quantity;
    private double unitPrice;
    private double totalPrice;

    public OrderItem(String orderItemId, String productId, int quantity, double unitPrice, double totalPrice) {
        this.orderItemId = orderItemId;
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.totalPrice = totalPrice;
    }
}
