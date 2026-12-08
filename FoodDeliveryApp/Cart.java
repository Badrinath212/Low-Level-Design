package FoodDeliveryApp;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Cart {
    private final String cartID;
    private final Customer customer;
    private final Map<CartItem, Integer> items;

    public Cart(String cartID, Customer customer, Map<CartItem, Integer> items) {
        this.cartID = Objects.requireNonNull(cartID, "Cart ID cannot be null");
        this.customer = Objects.requireNonNull(customer, "Customer cannot be null");
        this.items = new HashMap<>();
        for (Map.Entry<CartItem, Integer> entry : Objects.requireNonNull(items, "Items cannot be null").entrySet()) {
            Integer quantity = Objects.requireNonNull(entry.getValue(), "Cart item quantity cannot be null");
            addItem(entry.getKey(), quantity);
        }
    }

    public String getCartID() {
        return cartID;
    }

    public Map<CartItem, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }

    public Customer getCustomer() {
        return customer;
    }

    public void addItem(CartItem item, int quantity) {
        Restaurant restaurant = validateItem(item, quantity);
        for (CartItem existingItem : items.keySet()) {
            Restaurant existingRestaurant = existingItem.getMenu().getRestaurant();
            if (!existingRestaurant.getRestaurantID().equals(restaurant.getRestaurantID())) {
                throw new IllegalArgumentException("Cannot add items from multiple restaurants to the same cart.");
            }
        }
        items.put(item, quantity);
    }

    private Restaurant validateItem(CartItem item, int quantity) {
        Objects.requireNonNull(item, "Cart item cannot be null");
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
        Restaurant restaurant = Objects.requireNonNull(
                Objects.requireNonNull(item.getMenu(), "Cart item menu cannot be null").getRestaurant(),
                "Cart item restaurant cannot be null");
        Objects.requireNonNull(restaurant.getRestaurantID(), "Restaurant ID cannot be null");
        return restaurant;
    }

    public Restaurant getRestaurant() {
        if (items.isEmpty()) {
            throw new IllegalStateException("Cannot get the restaurant from an empty cart.");
        }
        return items.keySet().iterator().next().getMenu().getRestaurant();
    }

    public void clear() {
        items.clear();
    }

    public void removeItem(CartItem item) {
        items.remove(item);
    }

    public void updateItemQuantity(CartItem item, int quantity) {
        Objects.requireNonNull(item, "Cart item cannot be null");
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
        if (!items.containsKey(item)) {
            throw new IllegalArgumentException("Cart does not contain the specified item.");
        }
        items.put(item, quantity);
    }
}
