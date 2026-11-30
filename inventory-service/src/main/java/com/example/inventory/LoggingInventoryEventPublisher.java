package com.example.inventory;

import com.example.common.InventoryResultEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LoggingInventoryEventPublisher implements InventoryEventPublisher {
    private static final Logger log = LoggerFactory.getLogger(LoggingInventoryEventPublisher.class);

    @Override
    public void publishInventoryResult(InventoryResultEvent event) {
        log.info("[TODO-KAFKA] Chưa gửi lên Kafka, chỉ log event: {}", event);
    }
}
