package com.example.notification;

import com.example.common.InventoryResultEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class NotificationService {
    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    private final List<Notification> sent = new CopyOnWriteArrayList<>();

    public List<Notification> findAll() {
        return List.copyOf(sent);
    }

    /**
     * TODO: Hàm này sẽ được gọi từ Kafka consumer khi nhận InventoryResultEvent.
     * Giả lập gửi email bằng cách ghi log + lưu vào danh sách.
     */
    public Notification notifyOrderResult(InventoryResultEvent event) {
        String message = event.success()
                ? "Đơn hàng " + event.orderId() + " đã được xác nhận."
                : "Đơn hàng " + event.orderId() + " bị từ chối: " + event.reason();

        Notification n = new Notification(event.orderId(), event.customerEmail(), message, Instant.now());
        sent.add(n);
        log.info("Gửi email tới {}: {}", n.to(), n.message());
        return n;
    }
}
