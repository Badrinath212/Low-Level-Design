package com.badri;

import java.time.Instant;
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

    public Order(String orderId, String customerId, List<OrderItem> orderItems, Reservation reservation) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.orderItems = orderItems;
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
        this.paymentStatus = PaymentStatus.PENDING;
        this.orderStatus = OrderStatus.PENDING;
        this.reservation = reservation;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }
}
