package com.badri;

import java.time.Duration;
import java.time.Instant;

public class Reservation {
    private String reservationId;
    private String customerId;
    private String orderId;
    private Instant expiryAt;

    public Reservation(String reservationId, String customerId, String orderId) {
        this.reservationId = reservationId;
        this.customerId = customerId;
        this.orderId = orderId;
        this.expiryAt = Instant.now().plus(Duration.ofMinutes(10));
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getOrderId() {
        return orderId;
    }
}
