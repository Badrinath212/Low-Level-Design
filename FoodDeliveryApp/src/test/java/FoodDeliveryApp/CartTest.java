package FoodDeliveryApp;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashMap;

import org.junit.jupiter.api.Test;

class CartTest {
    @Test
    void rejectsItemsFromDifferentRestaurants() {
        Customer customer = new Customer("C1", "Alice", "alice@example.com", "555-0100", "Address");
        Restaurant firstRestaurant = restaurant("R1");
        Restaurant secondRestaurant = restaurant("R2");
        Cart cart = new Cart("CART1", customer, new HashMap<>());

        cart.addItem(item("I1", firstRestaurant), 1);

        assertThrows(IllegalArgumentException.class,
                () -> cart.addItem(item("I2", secondRestaurant), 1));
        assertEquals(1, cart.getItems().size());
    }

    @Test
    void rejectsZeroQuantity() {
        Customer customer = new Customer("C1", "Alice", "alice@example.com", "555-0100", "Address");
        Restaurant restaurant = restaurant("R1");
        Cart cart = new Cart("CART1", customer, new HashMap<>());

        assertThrows(IllegalArgumentException.class, () -> cart.addItem(item("I1", restaurant), 0));
        assertEquals(0, cart.getItems().size());
    }

    private static Restaurant restaurant(String id) {
        Menu menu = new Menu("M" + id, null, new java.util.ArrayList<>());
        Restaurant restaurant = new Restaurant(id, "Restaurant " + id, "Address", "555-0100", id + "@example.com", menu);
        menu.setRestaurant(restaurant);
        return restaurant;
    }

    private static CartItem item(String id, Restaurant restaurant) {
        return new CartItem(id, "Item " + id, "Description", 5.0, 1,
                ItemStatus.AVAILABLE, FoodType.VEG, restaurant.getMenu());
    }
}
