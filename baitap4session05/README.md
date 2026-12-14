# Bài 4 Session 05 – Thêm header vào phản hồi

## Hai cách chạy

- **Java (mặc định)** – `ResponseHeaderFilter` dùng `beforeCommit` để đặt header ngay trước khi Gateway gửi phản hồi.
- **Cấu hình** – Thêm `--spring.profiles.active=properties` vào **Program arguments** của Gateway và chạy lại. Spring bật `AddResponseHeader` trong `application.properties` và tắt `ResponseHeaderFilter` để tránh trùng header.

Nếu Gateway báo lỗi trước khi chọn được route, `GatewayErrorHeaderFilter` thêm header cho phản hồi lỗi đó ở cả hai chế độ.

## Kiểm tra bằng Postman

1. Chạy Eureka Server của `baitap1session04`. Trong `baitap2session04`, chạy `.\customer-service\start-postgres.ps1` rồi chạy `CustomerServiceApplication` với tham số `--spring.application.name=CustomerService --server.port=8092`.
2. Khi Eureka hiện `CUSTOMERSERVICE` ở trạng thái `UP`, mở bài này bằng IntelliJ với JDK 21 và chạy `ApiGatewayApplication` trên cổng `8080`.
3. Gửi `GET http://localhost:8080/api/v1/auth/1`. Mở tab **Headers** trong phần phản hồi của Postman và tìm dòng sau.

```http
X-System-Name: Api-Gateway-System
```
