package com.badri;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class Order {
    private String orderId;
    private String customerId;
    private List<OrderItem> orderItems;
    private OrderStatus orderStatus;
    private Instant createdAt;
    private Instant updatedAt;
    private PaymentStatus paymentStatus;
    private Reservation reservation;

    public Order(String orderId, String customerId, List<OrderItem> orderItems) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.orderItems = orderItems;
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
        this.paymentStatus = PaymentStatus.PENDING;
        this.orderStatus = OrderStatus.CONFIRMED;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }
}
