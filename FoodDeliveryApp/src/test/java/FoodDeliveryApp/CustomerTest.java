package FoodDeliveryApp;

import org.junit.jupiter.api.Test;

import FoodDeliveryApp.Cart;
import java.util.HashMap;
import FoodDeliveryApp.Customer;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CustomerTest {
    @Test
    public void testCartSetting() {
        Customer customer1 = new Customer("C001", "Alice", "alice@example.com", "555-0789", "789 Oak St");
        Customer customer2 = new Customer("C002", "Bob", "bob@example.com", "555-0123", "321 Pine St");
        Cart cart1 = new Cart("CART1", customer1, new HashMap<>());
        assertThrows(IllegalArgumentException.class, () -> customer2.setCart(cart1));
        assertEquals(null, customer2.getCart());
    }
}
