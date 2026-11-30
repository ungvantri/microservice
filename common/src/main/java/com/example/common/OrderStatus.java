package com.example.common;

public enum OrderStatus {
    PENDING,    // vừa tạo, chờ kiểm tra kho
    CONFIRMED,  // kho đã giữ hàng thành công
    REJECTED    // kho không đủ hàng
}
