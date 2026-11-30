package com.example.order;

import com.example.common.OrderStatus;

import java.time.Instant;

public class Order {
    private final String id;
    private final String productId;
    private final int quantity;
    private final String customerEmail;
    private final Instant createdAt;
    private OrderStatus status;

    public Order(String id, String productId, int quantity, String customerEmail) {
        this.id = id;
        this.productId = productId;
        this.quantity = quantity;
        this.customerEmail = customerEmail;
        this.createdAt = Instant.now();
        this.status = OrderStatus.PENDING;
    }

    public String getId() { return id; }
    public String getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public String getCustomerEmail() { return customerEmail; }
    public Instant getCreatedAt() { return createdAt; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}
