package com.example.order;

import com.example.common.OrderCreatedEvent;
import com.example.common.OrderStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository repository;
    private final OrderEventPublisher eventPublisher;

    public OrderService(OrderRepository repository, OrderEventPublisher eventPublisher) {
        this.repository = repository;
        this.eventPublisher = eventPublisher;
    }

    public Order create(CreateOrderRequest req) {
        Order order = new Order(UUID.randomUUID().toString(), req.productId(), req.quantity(), req.customerEmail());
        repository.save(order);
        log.info("Đã tạo order {} (status={})", order.getId(), order.getStatus());

        eventPublisher.publishOrderCreated(new OrderCreatedEvent(
                order.getId(), order.getProductId(), order.getQuantity(),
                order.getCustomerEmail(), order.getCreatedAt()));
        return order;
    }

    public List<Order> findAll() {
        return repository.findAll();
    }

    public Order findById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy order " + id));
    }

    /**
     * TODO: Hàm này sẽ được gọi từ Kafka consumer khi nhận InventoryResultEvent
     * (success -> CONFIRMED, fail -> REJECTED).
     */
    public Order updateStatus(String orderId, OrderStatus newStatus) {
        Order order = findById(orderId);
        order.setStatus(newStatus);
        log.info("Order {} chuyển sang {}", orderId, newStatus);
        return order;
    }
}
