package com.example.common;

/** Sự kiện: inventory-service đã xử lý xong yêu cầu giữ hàng cho một đơn. */
public record InventoryResultEvent(
        String orderId,
        String customerEmail,
        boolean success,
        String reason) {
}
