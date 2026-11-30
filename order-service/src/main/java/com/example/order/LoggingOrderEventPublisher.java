package com.example.order;

import com.example.common.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LoggingOrderEventPublisher implements OrderEventPublisher {
    private static final Logger log = LoggerFactory.getLogger(LoggingOrderEventPublisher.class);

    @Override
    public void publishOrderCreated(OrderCreatedEvent event) {
        log.info("[TODO-KAFKA] Chưa gửi lên Kafka, chỉ log event: {}", event);
    }
}
