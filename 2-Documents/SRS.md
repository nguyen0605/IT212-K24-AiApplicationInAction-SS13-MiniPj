# Software Requirements Specification (SRS)
**Project Name**: TechNova Smart E-Shop
**Version**: 1.0
**Date**: 2026-07-17

---

## 1. Introduction

### 1.1 Purpose
Tài liệu SRS này mô tả các yêu cầu kỹ thuật, nghiệp vụ và phi chức năng cho hệ thống "Smart E-Shop" của công ty TechNova. Hệ thống này nhằm mục đích số hóa quy trình bán lẻ thiết bị điện tử, thay thế hoàn toàn sổ sách và Excel.

### 1.2 Scope
Hệ thống cung cấp tính năng:
- **Khách hàng**: Duyệt, xem chi tiết sản phẩm (điện thoại, laptop), đăng ký/đăng nhập, thêm vào giỏ hàng và thanh toán trực tuyến.
- **Nhân viên kho (Staff)**: Đăng nhập quản trị, quản lý thông tin sản phẩm (Thêm, Sửa, Xóa).
- **Quản lý (Manager)**: Xem thống kê doanh thu, cấp quyền cho nhân viên khác.

---

## 2. Overall Description

### 2.1 User Characteristics (Actors)
Dựa vào quá trình phân tích, hệ thống bao gồm 3 tác nhân chính:
1. **Khách hàng (Customer)**: Người dùng phổ thông, có nhu cầu mua sắm.
2. **Nhân viên kho (Staff)**: Nhân viên quản lý kho hàng của TechNova.
3. **Quản lý (Manager)**: Quản lý cửa hàng hoặc Giám đốc.

### 2.2 Use Case Diagram
Dưới đây là sơ đồ Use Case thể hiện tương tác của các Actors với hệ thống:

![Use Case Diagram](./images/usecase.png)

---

## 3. Data Model (ERD)
Sơ đồ Thực thể Kết nối (ERD) thể hiện cấu trúc cơ sở dữ liệu cốt lõi của hệ thống, bao gồm Users, Roles, Products, Orders, và Order_Items.

![ERD Diagram](./images/erd.png)

---

## 4. Specific Requirements

### 4.1 Functional Requirements (FR)

| ID | Feature | Description | Actor |
|---|---|---|---|
| FR-01 | Đăng ký & Đăng nhập | Người dùng phải có thể đăng ký tài khoản mới và đăng nhập an toàn. | All |
| FR-02 | Xem sản phẩm | Khách hàng có thể tìm kiếm và xem chi tiết sản phẩm. | Customer |
| FR-03 | Quản lý giỏ hàng | Khách hàng có thể thêm, bớt sản phẩm trong giỏ hàng. Yêu cầu đăng nhập. | Customer |
| FR-04 | Thanh toán | Khách hàng tiến hành đặt hàng và thanh toán. | Customer |
| FR-05 | Quản lý sản phẩm | Nhân viên kho có quyền Thêm, Sửa, Xóa sản phẩm. Khách hàng không thể truy cập. | Staff, Manager |
| FR-06 | Thống kê doanh thu | Xem báo cáo tổng doanh thu theo thời gian. | Manager |
| FR-07 | Cấp quyền hệ thống | Quản lý có thể thay đổi Role (Staff/Manager/User) cho các tài khoản. | Manager |

### 4.2 Non-Functional Requirements (NFR)

| ID | Category | Requirement |
|---|---|---|
| NFR-01 | Security | Dữ liệu khách hàng phải được bảo mật tuyệt đối. Mật khẩu phải được mã hóa (BCrypt). Sử dụng JWT để xác thực API (Stateless). |
| NFR-02 | Performance | Hệ thống API phải đạt hiệu suất cao, phản hồi nhanh để phục vụ hàng chục ngàn người truy cập đồng thời. Bắt buộc xử lý N+1 Query trong Database. |
| NFR-03 | Reliability | Cơ sở dữ liệu phải ổn định, không được phép sập khi có lượng tải cao. |
| NFR-04 | Authorization | Trả về chuẩn HTTP 401 (Unauthorized) nếu chưa đăng nhập, và 403 (Forbidden) nếu truy cập sai quyền (dưới định dạng JSON). |

---
*Tài liệu được sinh và chuẩn hóa với sự hỗ trợ của AI dựa trên yêu cầu từ Giám đốc TechNova.*
