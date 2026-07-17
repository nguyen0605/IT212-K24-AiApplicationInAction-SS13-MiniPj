# Nhật ký Prompts (AI Prompts Log)
**Dự án**: TechNova Smart E-Shop
**Mục đích**: Ghi lại các prompt đã sử dụng để phân tích nghiệp vụ, thiết kế hệ thống và sinh mã nguồn với AI.

## Giai đoạn 1: Phân tích Nghiệp vụ (Business Analysis)

### Prompt 1: Đóng vai Senior BA & Bóc tách yêu cầu (Requirements Elicitation)
**Role**: Senior Business Analyst (BA).
**Prompt**:
> Bạn là một Senior Business Analyst. Khách hàng của tôi là Giám đốc công ty Bán lẻ thiết bị điện tử "TechNova". 
> Dưới đây là yêu cầu thô từ Giám đốc: 
> "Tôi muốn một cái hệ thống web để bán hàng. Khách hàng có thể lên đó xem điện thoại, laptop, bỏ vào giỏ hàng rồi thanh toán. Cơ mà trước khi mua họ phải đăng ký tài khoản và đăng nhập nhé. Hệ thống phải bảo mật, không được để lộ thông tin khách. Về phần nhân viên của tôi, họ cần một trang quản trị (Admin). Trong đó, nhân viên kho thì chỉ được thêm, sửa, xóa sản phẩm. Còn quản lý (Manager) thì được xem thống kê doanh thu và cấp quyền cho nhân viên khác. Khách hàng tuyệt đối không được mò vào trang của Admin. Hệ thống sau này dự kiến có hàng chục ngàn người truy cập cùng lúc nên API phải chạy nhanh, cơ sở dữ liệu không được sập."
> 
> Yêu cầu: Hãy bóc tách đoạn văn trên và phân loại thành:
> 1. Các tác nhân (Actors).
> 2. Yêu cầu chức năng (Functional Requirements - FR).
> 3. Yêu cầu phi chức năng (Non-functional Requirements - NFR).

### Prompt 2: Thiết kế Sơ đồ Use Case (UML Design)
**Prompt**:
> Dựa vào các tác nhân và yêu cầu chức năng (FR) đã phân tích ở trên, hãy sinh mã code Mermaid để vẽ Sơ đồ Use Case tổng quan cho hệ thống TechNova E-Shop. Mã Mermaid cần rõ ràng, sử dụng hướng `left to right` (LR) hoặc `top down` (TD) để dễ nhìn.

### Prompt 3: Thiết kế Sơ đồ ERD
**Prompt**:
> Tiếp tục với hệ thống TechNova, hãy thiết kế Sơ đồ thực thể kết nối (ERD) bằng mã code Mermaid. 
> Yêu cầu bắt buộc phải bao gồm các bảng cốt lõi: Users, Roles, Products, Orders, Order_Items. Thể hiện rõ các mối quan hệ 1-N hoặc N-N, các khóa chính (PK) và khóa ngoại (FK).

### Prompt 4: Lập tài liệu Đặc tả SRS
**Prompt**:
> Dựa trên toàn bộ phân tích từ Actor, FR, NFR, Use Case và ERD, hãy tổng hợp lại thành một tài liệu Software Requirements Specification (SRS) tuân thủ theo chuẩn IEEE. 
> Tài liệu cần có các mục chính: 
> 1. Introduction (Purpose, Scope)
> 2. Overall Description (User Characteristics)
> 3. Specific Requirements (FR, NFR)
> Định dạng output dưới dạng Markdown để tôi có thể dễ dàng làm báo cáo.

---

## Giai đoạn 2: Phát triển Backend API bằng Spring Boot

### Prompt 5: Sinh Entity & Xử lý N+1 Query
**Role**: Senior Java/Spring Boot Developer (Pair-Programmer).
**Prompt**:
> Dựa vào ERD đã thiết kế (gồm Users, Roles, Products, Orders, Order_Items), hãy sinh mã Java (Spring Boot Data JPA) cho các class Entity tương ứng.
> Yêu cầu kỹ thuật BẮT BUỘC: 
> 1. Xử lý triệt để bài toán N+1 Query.
> 2. Tất cả các quan hệ OneToMany, ManyToOne, ManyToMany phải cấu hình `FetchType.LAZY`.
> 3. Tạo sẵn cấu trúc Repository interface và sử dụng `@EntityGraph` để fetch dữ liệu thay vì fetch Eager. Dùng Lombok để giảm boilerplate code.

### Prompt 6: Cấu hình Spring Security 6 & JWT
**Prompt**:
> Hệ thống cần bảo mật bằng Spring Security 6 và JWT (JSON Web Token).
> Hãy sinh mã cấu hình bảo mật với các yêu cầu:
> - Tích hợp JWT Token (có hạn mức thời gian sống).
> - Phân quyền API:
>   - `/api/v1/public/**`: Permit All.
>   - `/api/v1/admin/products/**`: Yêu cầu quyền `STAFF` hoặc `MANAGER`.
>   - `/api/v1/admin/users/**`: Yêu cầu quyền `MANAGER`.
> - Cấu hình Custom Exception handling (`AuthenticationEntryPoint` và `AccessDeniedHandler`) để trả về lỗi 401 (Unauthorized) và 403 (Forbidden) dưới định dạng JSON nguyên chuẩn, không dùng trang báo lỗi mặc định của Spring.

### Prompt 7: Phát triển Core Business Logic & Validation
**Prompt**:
> Hãy viết code cho các tầng Controller, Service và DTO liên quan đến chức năng Quản lý Sản phẩm (Product).
> Yêu cầu:
> - Sử dụng `@RestController` và `ResponseEntity`.
> - Bắt buộc có Data Validation trong DTO (VD: `@NotBlank` cho tên sản phẩm, `@Positive` cho giá tiền).
> - Code phải chia package chuẩn MVC/Layered Architecture, không để lộ logic nghiệp vụ ra Controller. Có JavaDoc ngắn gọn giải thích chức năng.
