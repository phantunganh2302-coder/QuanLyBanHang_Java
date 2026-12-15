# QUẢN LÝ BÁN HÀNG - Java Swing + MySQL

## 1. Công nghệ
- JDK 17+
- Java Swing
- MySQL 8
- JDBC / MySQL Connector/J
- Maven
- MVC + DAO

## 2. Cài đặt
1. Cài JDK 17 và MySQL Server (có thể dùng MySQL Workbench).
2. Mở MySQL Workbench, mở file `database/ql_banhang.sql`, nhấn tia sét để chạy toàn bộ script.
3. Mở `src/main/java/com/quanlybanhang/database/DatabaseConnection.java`.
4. Đổi `YOUR_MYSQL_PASSWORD` thành mật khẩu MySQL của máy bạn. Nếu MySQL không đặt mật khẩu thì để chuỗi rỗng `""`.
5. Mở thư mục dự án bằng IntelliJ IDEA: File > Open > chọn thư mục có `pom.xml`.
6. Chờ Maven tải thư viện. Chạy file `src/main/java/com/quanlybanhang/Main.java`.

## 3. Tài khoản thử nghiệm
- Admin: `admin` / `admin123`
- Staff: `staff` / `staff123`

Staff được phép bán hàng và xem hóa đơn; Admin có thêm quyền quản lý sản phẩm, khách hàng và xem thống kê.

## 4. Chức năng đã có
- Đăng nhập theo vai trò.
- Thêm/cập nhật/xóa sản phẩm và khách hàng.
- Tạo giỏ hàng và thanh toán.
- Kiểm tra tồn kho trước khi bán, cập nhật kho trong transaction.
- Lưu hóa đơn và chi tiết hóa đơn.
- Cộng điểm tích lũy theo tổng tiền.
- Xem danh sách hóa đơn và tổng doanh thu.

## 5. Đưa lên GitHub
1. Tạo repository mới trên GitHub, không cần thêm README nếu đã có README ở đây.
2. Mở Terminal tại thư mục dự án.
3. Chạy:
   ```bash
   git init
   git add .
   git commit -m "Initial sales management system"
   git branch -M main
   git remote add origin https://github.com/USERNAME/REPOSITORY.git
   git push -u origin main
   ```
4. Thay `USERNAME` và `REPOSITORY` bằng thông tin repository của bạn.

## Lưu ý
- Mật khẩu trong ví dụ được lưu dạng văn bản để dễ chạy bài thực hành; không dùng cách này cho hệ thống thật. Dự án thực tế cần mã hóa mật khẩu bằng BCrypt.
- Phần quét mã vạch, xuất PDF, biểu đồ trực quan và bộ lọc báo cáo theo ngày/tháng/năm chưa được triển khai trong bản khởi tạo này.
