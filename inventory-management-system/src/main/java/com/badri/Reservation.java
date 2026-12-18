package com.badri;

import java.time.Duration;
import java.time.Instant;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Reservation {
    private String reservationId;
    private String customerId;
    private String orderId;
    private Instant expiryAt;
    private Map<String, Integer> reservedQuantities;

    public Reservation(String reservationId, String customerId, String orderId) {
        this.reservationId = reservationId;
        this.customerId = customerId;
        this.orderId = orderId;
        this.expiryAt = Instant.now().plus(Duration.ofMinutes(10));
        this.reservedQuantities = new HashMap<>();
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getOrderId() {
        return orderId;
    }

    synchronized void recordReservedQuantities(Map<String, Integer> quantities) {
        reservedQuantities.putAll(quantities);
    }

    public synchronized Map<String, Integer> getReservedQuantities() {
        return Collections.unmodifiableMap(new HashMap<>(reservedQuantities));
    }
}
