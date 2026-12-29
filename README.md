# CampusFix

CampusFix là ứng dụng theo dõi phiếu sửa chữa trong trường. Repo dùng Java 21, Spring Boot, Maven, SQLite và React 19 với TypeScript, Vite.

## Chạy trên Windows

Mở hai cửa sổ PowerShell từ thư mục gốc của repo. Cài Java 21 và Node.js 24 trước khi chạy.

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

```powershell
cd frontend
npm.cmd ci
npm.cmd run dev
```

Mở [CampusFix](http://localhost:5173) để xem danh sách phiếu. Backend nghe tại cổng 8080 và tự khởi tạo tệp `backend/app.db`. Danh sách trống là trạng thái ban đầu của database.

Xem [kiến trúc backend](docs/architecture.md) và [hướng dẫn phát triển](docs/development-guide.md).
