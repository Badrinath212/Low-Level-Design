package com.badri;

import java.time.Instant;

public class Reservation {
    private String reservationId;
    private String customerId;
    private Order order;
    private Instant expiryAt;
}
