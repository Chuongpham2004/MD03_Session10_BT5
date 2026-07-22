## [Bài tập 6] Kiểm soát Naming Convention và Data Format thực tế

**Bối cảnh:** Thẩm định và cấu trúc lại API cập nhật thông tin bác sĩ từ thiết kế lỗi của đồng nghiệp.
*API lỗi:* `POST /api/doctor/update-info?id=10`

### 1. Phân tích các điểm sai quy tắc RESTful

Đồng nghiệp đã vi phạm 5 nguyên tắc cốt lõi của REST:
1. **Sai HTTP Method:** Cập nhật toàn bộ thông tin phải dùng `PUT` (hoặc `PATCH` nếu cập nhật một phần), không dùng `POST` (vốn dành cho tạo mới).
2. **Danh từ số ít:** Tài nguyên `doctor` phải được viết ở dạng số nhiều là `doctors`.
3. **Chứa động từ trong URI:** Đường dẫn chứa từ `update-info`. URI chuẩn REST chỉ được chứa danh từ (tài nguyên), hành động cập nhật đã được thể hiện qua method `PUT`.
4. **Sai vị trí truyền định danh (ID):** ID của tài nguyên cần cập nhật phải nằm trên đường dẫn (Path Variable) thay vì truyền dạng Query Parameter (`?id=10`).
5. **Thiếu Versioning:** Không có phiên bản API (như `/v1/`), gây khó khăn cho việc bảo trì và nâng cấp sau này.

### 2. Sửa lại URL chuẩn xác

**API Chuẩn:** `PUT /api/v1/doctors/{id}`
*(Ví dụ gọi thực tế: `PUT /api/v1/doctors/10`)*

### 3. Thiết kế Request Body (Dữ liệu gửi lên)

Tuân thủ nghiêm ngặt chuẩn `camelCase` cho các Key trong JSON theo chuẩn giao tiếp Frontend - Backend:

```json
{
  "firstName": "Hoang Chuong",
  "lastName": "Pham",
  "specializationName": "Thần kinh học",
  "phoneNumber": "0987654321",
  "yearsOfExperience": 12,
  "isActive": true
}
```
Trường hợp 1: Cập nhật thành công (HTTP Status 200 OK)
```json
{
  "status": "success",
  "code": 200,
  "data": {
    "id": 10,
    "firstName": "Hoang Chuong",
    "lastName": "Pham",
    "specializationName": "Thần kinh học",
    "phoneNumber": "0987654321",
    "yearsOfExperience": 12,
    "isActive": true
  }
}
```
Trường hợp 2: ID không tồn tại (HTTP Status 404 Not Found)
```json
{
"timestamp": "21-07-2026 21:55:00",
"status": 404,
"error": "Not Found",
"message": "Không tìm thấy bác sĩ với ID: 10",
"path": "/api/v1/doctors/10"
}
```