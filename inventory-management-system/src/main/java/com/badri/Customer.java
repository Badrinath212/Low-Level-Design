package com.badri;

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


    public void clearCart() {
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
}
