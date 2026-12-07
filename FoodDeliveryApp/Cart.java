package FoodDeliveryApp;

import java.util.Map;

public class Cart {
    private String cartID;
    private Customer customer;
    private Map<CartItem, Integer> items;

    public Cart(String cartID, Customer customer, Map<CartItem, Integer> items) {
        this.cartID = cartID;
        this.customer = customer;
        this.items = items;
    }

    public String getCartID() {
        return cartID;
    }

    public Map<CartItem, Integer> getItems() {
        return items;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void addItem(CartItem item, int quantity) {
        if (validateCart(item.getMenu().getRestaurant())) {
            items.put(item, quantity);
        } else {
            throw new IllegalArgumentException("Cannot add items from multiple restaurants to the same cart. Please clear the cart before adding items from a different restaurant.");
        }
    }

    private boolean validateCart(Restaurant restaurant) {
        for (CartItem item : items.keySet()) {
            if (!item.getMenu().equals(restaurant.getMenu())) {
                return false;
            }
        }
        return true;
    }

    public void removeItem(CartItem item) {
        items.remove(item);
    }

    public void updateItemQuantity(CartItem item, int quantity) {
        if (items.containsKey(item)) {
            items.put(item, quantity);
        }
    }
}
