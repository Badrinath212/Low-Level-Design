package com.badri;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class Order {
    private String orderId;
    private Customer customer;
    private List<OrderItem> orderItems;
    private OrderStatus orderStatus;
    private Instant createdAt;
    private Instant updatedAt;
    private PaymentStatus paymentStatus;
    private Reservation reservation;
}
