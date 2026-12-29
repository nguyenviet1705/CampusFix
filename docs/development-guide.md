# Hướng dẫn phát triển

## Kiểm tra trước khi mở PR

Chạy từ thư mục gốc trên PowerShell.

```powershell
cd backend
.\mvnw.cmd -B clean verify
cd ../frontend
npm.cmd ci
npm.cmd run lint
npm.cmd run test
npm.cmd run build
```

Trên macOS hoặc Linux dùng `sh ./mvnw` và `npm`. Backend chạy JUnit, kiểm thử tích hợp SQLite và ArchUnit. Frontend chạy ESLint, Vitest và build TypeScript/Vite.

## Nhánh và pull request

Tạo nhánh công việc từ `develop` rồi mở PR vào `develop`. Mở PR từ `develop` vào `main` khi chuẩn bị phát hành. Khi nhánh đích có thay đổi, dùng **Update branch** hoặc hợp nhất nhánh đích vào nhánh PR rồi push.

GitHub Actions khởi chạy hai job độc lập cho push và PR vào `main` hoặc `develop`. **Quality Gate** đạt khi cả hai job thành công.

Cấu hình bảo vệ cho từng nhánh `main` và `develop` yêu cầu PR, một approval hợp lệ, hủy approval cũ sau khi có thay đổi, giải quyết toàn bộ review comment, **Quality Gate** và cập nhật nhánh trước khi merge. Áp dụng quy tắc cho admin. Giữ force push và xóa nhánh đích ở trạng thái tắt.

Trong cài đặt Pull Requests, dùng Merge commit, bật gợi ý Update branch và tự động xóa nhánh nguồn sau khi merge.
