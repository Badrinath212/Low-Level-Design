package com.badri;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Cart {
    public String cartId;
    Map<CartItem, Integer> items = new HashMap<>();

    public synchronized double getTotalCost() {
        double totalAmount = 0;
        for (Map.Entry<CartItem, Integer> entry : items.entrySet()) {
            totalAmount += (entry.getValue() * entry.getKey().getUnitPrice());
        }
        return totalAmount;
    }

    public synchronized Map<CartItem, Integer> getCartItems() {
        Map<CartItem, Integer> copy = new HashMap<>();
        for (Map.Entry<CartItem, Integer> entry : items.entrySet()) {
            copy.put(entry.getKey(), entry.getValue());
        }
        return Collections.unmodifiableMap(copy);
    }

    public synchronized void clearItems() {
        items.clear();
    }

    public synchronized void addItemToCart(CartItem cartItem, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Qantity must be positive");
        }
        for (CartItem item : items.keySet()) {
            if (!item.getInventoryId().equals(cartItem.getInventoryId())) {
                throw new IllegalArgumentException("cart items must select from same warehouse inventory");
            }
        }
        items.put(cartItem, quantity);
    }

    public synchronized void updateCartItem(CartItem cartItem, int quantity) {
        if (!items.containsKey(cartItem)) {
            throw new IllegalArgumentException("Item is not present");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        items.put(cartItem, quantity);
    }

    public synchronized void deleteCartItem(CartItem cartItem) {
        if (!items.containsKey(cartItem)) {
            throw new IllegalArgumentException("Item is not present in cart");
        }
        items.remove(cartItem);
    }
}
