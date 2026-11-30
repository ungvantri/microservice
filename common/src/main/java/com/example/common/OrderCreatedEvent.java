package com.example.common;

import java.time.Instant;

/** Sự kiện: order-service vừa tạo đơn hàng mới. */
public record OrderCreatedEvent(
        String orderId,
        String productId,
        int quantity,
        String customerEmail,
        Instant createdAt) {
}
