# Báo cáo Bài 4: Truy vấn HQL tìm thuốc hết hạn

## Phần 1 - Phân tích: So sánh HQL và Native Query

*   **Native Query (SQL thuần):** Truy vấn trực tiếp lên các bảng và cột trong Database (ví dụ: `SELECT * FROM medicines WHERE expiry_date < NOW()`). Nếu Database thay đổi cấu trúc (như đổi tên bảng từ `medicines` thành `tbl_medicine`, hoặc đổi tên cột `expiry_date`), toàn bộ các câu lệnh SQL trong mã nguồn Java sẽ bị lỗi và phải sửa thủ công ở nhiều nơi.
*   **HQL (Hibernate Query Language):** Truy vấn dựa trên các Entity (Đối tượng Java) và thuộc tính của chúng (ví dụ: `SELECT m FROM Medicine m WHERE m.expiryDate < :currentDate`). 
*   **Sự an toàn của HQL:** Khi cấu hình Database thay đổi (đổi tên bảng, tên cột), ta chỉ cần cập nhật lại cấu hình mapping (`@Table`, `@Column`) trong class Entity. Mã nguồn HQL không cần phải sửa đổi vì nó chỉ làm việc với lớp Entity, giúp giảm thiểu rủi ro lỗi và dễ dàng bảo trì khi thay đổi cơ sở dữ liệu.