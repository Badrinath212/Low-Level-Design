package com.badri;

import java.time.Instant;

public class Reservation {
    private String reservationId;
    private String customerId;
    private String orderId;
    private Instant expiryAt;

    public String getReservationId() {
        return reservationId;
    }

    public String getOrderId() {
        return orderId;
    }
}
