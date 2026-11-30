# Kafka Practice – Spring Boot Microservices

Dự án **chưa có bất kỳ cấu hình hay dependency Kafka nào**. Bạn tự thêm để thực hành.

## Cấu trúc

| Module | Port | Vai trò |
|---|---|---|
| `common` | – | Event (`OrderCreatedEvent`, `InventoryResultEvent`) và enum `OrderStatus` |
| `order-service` | 8081 | Tạo / xem đơn hàng |
| `inventory-service` | 8082 | Quản lý tồn kho, giữ hàng cho đơn |
| `notification-service` | 8083 | Giả lập gửi thông báo cho khách |

## Luồng nghiệp vụ mục tiêu (khi đã có Kafka)

```
order-service --(OrderCreatedEvent)--> inventory-service
inventory-service --(InventoryResultEvent)--> order-service  (cập nhật CONFIRMED/REJECTED)
inventory-service --(InventoryResultEvent)--> notification-service (gửi thông báo)
```

## Chạy

```bash
mvn clean install
mvn -pl order-service spring-boot:run
mvn -pl inventory-service spring-boot:run
mvn -pl notification-service spring-boot:run
```

Thử:

```bash
curl -X POST localhost:8081/orders -H 'Content-Type: application/json' \
  -d '{"productId":"P001","quantity":2,"customerEmail":"a@example.com"}'
curl localhost:8081/orders
curl localhost:8082/inventory
curl localhost:8083/notifications
```

Sản phẩm mẫu: `P001` (100), `P002` (50), `P003` (0 – hết hàng, để test luồng thất bại).

## Các điểm cần bạn tự làm (tìm `TODO` trong code)

1. Thêm dependency `spring-kafka` vào các service cần dùng.
2. Cấu hình Kafka trong `application.yml` (bootstrap-servers, serializer/deserializer, group-id...).
3. **order-service**: viết `OrderEventPublisher` dùng `KafkaTemplate` (thay `LoggingOrderEventPublisher`);
   viết consumer nhận `InventoryResultEvent` rồi gọi `OrderService.updateStatus(...)`.
4. **inventory-service**: viết consumer nhận `OrderCreatedEvent` rồi gọi `InventoryService.reserve(...)`;
   viết `InventoryEventPublisher` dùng `KafkaTemplate`.
5. **notification-service**: viết consumer nhận `InventoryResultEvent` rồi gọi `NotificationService.notifyOrderResult(...)`.

## Bài tập mở rộng

- Dùng `orderId` làm key để đảm bảo thứ tự theo từng đơn.
- Nhiều partition + nhiều instance cùng consumer group.
- Hai consumer group khác nhau cùng đọc một topic (order + notification đọc `InventoryResultEvent`).
- Retry, Dead Letter Topic khi consumer lỗi.
- Idempotent consumer (nhận trùng event không được trừ kho 2 lần).
- Đảm bảo gửi event và lưu DB nhất quán (Transactional Outbox).
