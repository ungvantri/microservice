package com.example.inventory;

import com.example.common.InventoryResultEvent;

/**
 * Điểm cắm để gửi kết quả kiểm tra kho lên Kafka.
 * TODO: viết bản cài đặt dùng KafkaTemplate.
 */
public interface InventoryEventPublisher {
    void publishInventoryResult(InventoryResultEvent event);
}
