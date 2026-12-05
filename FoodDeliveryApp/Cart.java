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
        items.put(item, quantity);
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
