package com.example.inventory;

import com.example.common.InventoryResultEvent;
import com.example.common.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class InventoryService {
    private static final Logger log = LoggerFactory.getLogger(InventoryService.class);

    // Dữ liệu kho mẫu: productId -> số lượng tồn
    private final Map<String, Integer> stock = new ConcurrentHashMap<>(Map.of(
            "P001", 100,
            "P002", 50,
            "P003", 0   // hết hàng, dùng để test trường hợp thất bại
    ));

    private final InventoryEventPublisher eventPublisher;

    public InventoryService(InventoryEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    public Map<String, Integer> getAllStock() {
        return Map.copyOf(stock);
    }

    public Integer getStock(String productId) {
        return stock.get(productId);
    }

    /**
     * TODO: Hàm này sẽ được gọi từ Kafka consumer khi nhận OrderCreatedEvent.
     * Giữ hàng nếu đủ, sau đó phát InventoryResultEvent.
     */
    public synchronized InventoryResultEvent reserve(OrderCreatedEvent order) {
        Integer available = stock.get(order.productId());
        InventoryResultEvent result;

        if (available == null) {
            result = new InventoryResultEvent(order.orderId(), order.customerEmail(), false,
                    "Sản phẩm không tồn tại: " + order.productId());
        } else if (available < order.quantity()) {
            result = new InventoryResultEvent(order.orderId(), order.customerEmail(), false,
                    "Không đủ hàng (còn " + available + ", cần " + order.quantity() + ")");
        } else {
            stock.put(order.productId(), available - order.quantity());
            result = new InventoryResultEvent(order.orderId(), order.customerEmail(), true, "OK");
        }

        log.info("Kết quả giữ hàng cho order {}: {}", order.orderId(), result);
        eventPublisher.publishInventoryResult(result);
        return result;
    }
}
