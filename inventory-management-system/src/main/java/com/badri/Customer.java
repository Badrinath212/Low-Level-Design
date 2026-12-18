package com.badri;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Customer {
    private String customerId;
    private String customerName;
    private String emailId;
    private String contactNumber;
    private List<Order> orderHistory;
    private List<Order> currentOrders;
    private Cart cart;

    public Customer(String customerId, String customerName, String emailId, String contactNumber) {
        this.customerId = customerId;
        this.emailId = emailId;
        this.contactNumber = contactNumber;
        this.orderHistory = new ArrayList<>();
        this.currentOrders = new ArrayList<>();
    }

    public synchronized void clearCart() {
        cart = null;
    }

    public void addItemToCart(CartItem cartItem, int quantity) {
        cart.addItemToCart(cartItem, quantity);
    }

    public void updateCartItem(CartItem cartItem, int quantity) {
        cart.updateCartItem(cartItem, quantity);
    }

    public void deleteCartItem(CartItem cartItem) {
        cart.deleteCartItem(cartItem);
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getEmailId() {
        return emailId;
    }

    public synchronized void setCart() {
        cart = new Cart();
    }

    public synchronized Cart getCart() {
        return cart;
    }
}
