# BÁO CÁO BÀI TẬP: KIỂM THỬ TỰ ĐỘNG VỚI SELENIUM

## 1. Thông tin sinh viên
- **Họ và tên:** NGÔ NGỌC DUY
- **Mã số sinh viên:** 23010397
- **Môn học:** Đánh giá và kiểm định chất lượng phần mềm

---

## 2. Công cụ và Môi trường sử dụng
- **Ngôn ngữ:** Java (JDK 17)
- **Framework kiểm thử:** JUnit 5
- **Thư viện chính:** Selenium WebDriver v4.18.1
- **IDE quản lý:** Visual Studio Code (VS Code)
- **Trình duyệt thực thi:** Google Chrome
- **Website thử nghiệm:** [Demoblaze](https://www.demoblaze.com/)

---

## 3. Danh sách các Test Cases kịch bản tự động

| Kịch bản Test (Test Case) | Các bước thực hiện (Steps) | Kết quả mong đợi (Expected Result) | Trạng thái (Status) |
| :--- | :--- | :--- | :--- |
| **TC01: Đăng nhập hệ thống** | 1. Click 'Log in'<br>2. Nhập User/Pass chuẩn (`test`/`test`)<br>3. Nhấn Submit | Hệ thống hiển thị "Welcome test" trên thanh điều hướng. | **PASSED** |
| **TC02: Chọn danh mục & sản phẩm** | 1. Chọn danh mục 'Laptops'<br>2. Click chọn máy 'Sony vaio i5' | Trang chuyển hướng tới đúng trang chi tiết của sản phẩm đã chọn. | **PASSED** |
| **TC03: Thêm sản phẩm vào giỏ hàng**| 1. Nhấn nút 'Add to cart'<br>2. Đợi thông báo xác nhận từ hệ thống | Trình duyệt hiển thị hộp thoại Alert với nội dung "Product added". | **PASSED** |

---

## 4. Hướng dẫn chạy dự án trên máy cục bộ (Local)
1. Clone dự án về máy:[ `git clone <Dán_Đường_Dẫn_Repo_Của_Bạn_Vào_Đây>`](https://github.com/ngocduy0911/lap9/new/main)
2. Mở thư mục dự án bằng **Visual Studio Code**.
3. Cài đặt extension `Extension Pack for Java`.
4. Mở file `pom.xml` để máy tự động tải các Dependency Maven.
5. Tìm đến file `src/test/java/com/example/WebAutomationTest.java` và bấm nút **Run Test** hiển thị mờ trên đầu class để chạy.
