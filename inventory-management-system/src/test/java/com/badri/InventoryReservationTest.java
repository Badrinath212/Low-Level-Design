package com.badri;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

import junit.framework.TestCase;

public class InventoryReservationTest extends TestCase {
    public void testMultiProductReservationIsAllOrNothing() {
        InventoryItem firstItem = createItem("item-1", "product-1", 5);
        InventoryItem secondItem = createItem("item-2", "product-2", 1);
        Inventory inventory = new Inventory("inventory-1", "warehouse-1", Arrays.asList(firstItem, secondItem));

        Map<String, Integer> quantities = new HashMap<>();
        quantities.put("product-1", 3);
        quantities.put("product-2", 2);

        assertFalse(inventory.reserveQuantities(
                new Reservation("reservation-1", "customer-1", "order-1"), quantities));
        assertEquals(5, firstItem.getAvailableQuantity());
        assertEquals(0, firstItem.getReservedQuantity());
        assertEquals(1, secondItem.getAvailableQuantity());
        assertEquals(0, secondItem.getReservedQuantity());
    }

    public void testConcurrentReservationsDoNotOversell() throws InterruptedException {
        final InventoryItem item = createItem("item-1", "product-1", 5);
        final Inventory inventory = new Inventory("inventory-1", "warehouse-1", Arrays.asList(item));
        final CountDownLatch ready = new CountDownLatch(2);
        final CountDownLatch start = new CountDownLatch(1);
        final AtomicInteger successfulReservations = new AtomicInteger();

        Runnable reservationAttempt = new Runnable() {
            @Override
            public void run() {
                ready.countDown();
                try {
                    start.await();
                    Map<String, Integer> quantities = new HashMap<>();
                    quantities.put("product-1", 4);
                    if (inventory.reserveQuantities(
                            new Reservation("reservation-" + Thread.currentThread().getId(),
                                    "customer-1", "order-" + Thread.currentThread().getId()),
                            quantities)) {
                        successfulReservations.incrementAndGet();
                    }
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        Thread first = new Thread(reservationAttempt);
        Thread second = new Thread(reservationAttempt);
        first.start();
        second.start();
        ready.await();
        start.countDown();
        first.join();
        second.join();

        assertEquals(1, successfulReservations.get());
        assertEquals(1, item.getAvailableQuantity());
        assertEquals(4, item.getReservedQuantity());
    }

    private InventoryItem createItem(String itemId, String productId, int availableQuantity) {
        Product product = new Product(productId, productId, "description", 1.0, "inventory-1");
        return new InventoryItem(itemId, product, 0, availableQuantity, 1);
    }
}
