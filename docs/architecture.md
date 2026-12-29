# Kiến trúc CampusFix

CampusFix là một monorepo với trình duyệt React, một dịch vụ Spring Boot và SQLite trên máy chạy dịch vụ. Báo cáo mô tả ring model xoay quanh vòng đời `Ticket`. Repo áp dụng Hexagonal Architecture (Ports and Adapters) cho backend.

- `domain` định nghĩa `Ticket` và các trạng thái của phiếu.
- `application` định nghĩa use case và các port nhận yêu cầu và truy xuất dữ liệu.
- `adapter.in.web` nhận yêu cầu REST, gọi input port và chuyển kết quả sang DTO.
- `adapter.out.persistence` thực thi output port lưu trữ bằng Spring JDBC.
- `infrastructure.config` lắp ghép use case và adapter bằng Spring.

Luồng chạy từ React qua REST controller đến `ListTickets`, sau đó qua `TicketRepository` để đọc SQLite. Chiều phụ thuộc trong mã nguồn đi từ các adapter về các port. ArchUnit kiểm tra sự độc lập của phần lõi, giới hạn phụ thuộc của web adapter, yêu cầu persistence adapter triển khai output port và phát hiện chu trình giữa các package cấp cao.

Luồng mẫu `GET /api/v1/tickets` kiểm tra tích hợp với SQLite. Backend dev nghe trên localhost. Đăng nhập trường, phân quyền và cập nhật vòng đời phiếu thuộc các use case tiếp theo.
