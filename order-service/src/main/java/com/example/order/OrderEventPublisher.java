package com.example.order;

import com.example.common.OrderCreatedEvent;

/**
 * Điểm cắm (hook) để bạn gửi event lên Kafka.
 * Hiện tại chỉ có bản cài đặt ghi log: {@link LoggingOrderEventPublisher}.
 * TODO: tạo bản cài đặt dùng KafkaTemplate rồi bỏ @Component ở bản log.
 */
public interface OrderEventPublisher {
    void publishOrderCreated(OrderCreatedEvent event);
}
