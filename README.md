# Todo App Backend

REST API backend cho ứng dụng quản lý công việc cá nhân.

## Công nghệ sử dụng
- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- PostgreSQL (Supabase)
- JWT Authentication

## Tính năng
- Đăng ký, đăng nhập với BCrypt
- Xác thực bằng JWT
- CRUD công việc theo từng người dùng
- Phân quyền: chỉ chủ sở hữu mới sửa/xóa được task của mình

## Cài đặt
1. Clone repo
2. Copy `application.properties.example` → `application.properties`
3. Điền thông tin database và JWT secret
4. Chạy `mvn spring-boot:run`