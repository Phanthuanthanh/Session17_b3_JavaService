# Phân tích logic - Phân quyền nâng cao: Hệ thống Quản lý Dự án

## 1. Annotation được ưu tiên lựa chọn
* Ưu tiên sử dụng annotation `@PreAuthorize`.

---

## 2. Giải thích sự khác biệt và lý do lựa chọn

### Sự khác biệt:
* **`@Secured`:** Chỉ cho phép kiểm tra danh sách các chuỗi tên quyền (Role) cố định được khai báo trước (Ví dụ: `@Secured("ROLE_PO")`). Không có khả năng đọc tham số hoặc tính toán logic động.
* **`@PreAuthorize`:** Hỗ trợ ngôn ngữ biểu thức **SpEL (Spring Expression Language)**. Cho phép đọc trực tiếp tham số truyền vào phương thức (như `taskId`) và có thể gọi một Bean Service khác lên để truy vấn dữ liệu thực tế.

### Lý do lựa chọn trong trường hợp này:
* Nghiệp vụ hệ thống yêu cầu kiểm tra điều kiện động: *"Chỉ người tạo ra một tác vụ mới được phép xóa tác vụ đó"*.
* Để giải quyết, hệ thống bắt buộc phải lấy được biến `taskId` từ URL, sau đó đối chiếu tên tài khoản đang đăng nhập với thông tin người tạo tác vụ lưu dưới cơ sở dữ liệu. `@Secured` hoàn toàn không có khả năng xử lý logic phức tạp này, do đó `@PreAuthorize` là lựa chọn duy nhất đáp ứng được yêu cầu đề ra.