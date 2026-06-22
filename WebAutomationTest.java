package com.example;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class WebAutomationTest {

    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void setUp() {
        // Khởi tạo trình duyệt Chrome tự động
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.demoblaze.com/");
    }

    @Test
    @Order(1)
    @DisplayName("Test Case 01: Đăng nhập tài khoản thành công")
    public void testLogin() {
        // 1. Click nút Log in trên thanh menu
        driver.findElement(By.id("login2")).click();

        // 2. Chờ modal hiện lên và điền thông tin tài khoản demo
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));
        driver.findElement(By.id("loginusername")).sendKeys("test");
        driver.findElement(By.id("loginpassword")).sendKeys("test");

        // 3. Click nút Log in trong khung modal
        driver.findElement(By.xpath("//button[contains(text(),'Log in')]")).click();

        // 4. Kiểm tra xem đã đăng nhập thành công chưa
        WebElement nameUser = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
        Assertions.assertTrue(nameUser.getText().contains("Welcome test"));
        System.out.println("-> TC01: Đang nhap thanh cong!");
    }

    @Test
    @Order(2)
    @DisplayName("Test Case 02: Chọn xem danh mục và Click vào sản phẩm")
    public void testSelectProduct() {
        // 1. Click chọn danh mục Laptops
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Laptops"))).click();

        // 2. Chọn máy Sony vaio i5
        WebElement productLink = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sony vaio i5")));
        productLink.click();

        // 3. Kiểm tra xem trang chi tiết sản phẩm đã tải ra đúng tên chưa
        WebElement productTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("name")));
        Assertions.assertEquals("Sony vaio i5", productTitle.getText());
        System.out.println("-> TC02: Chon san pham thanh cong!");
    }

    @Test
    @Order(3)
    @DisplayName("Test Case 03: Thêm sản phẩm vào giỏ hàng")
    public void testAddToCart() {
        // 1. Click nút Add to cart màu xanh
        WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]")));
        addToCartBtn.click();

        // 2. Chờ thông báo Alert (pop-up bật lên) xuất hiện và ấn OK
        wait.until(ExpectedConditions.alertIsPresent());
        String alertText = driver.switchTo().alert().getText();
        Assertions.assertEquals("Product added", alertText);
        driver.switchTo().alert().accept();

        System.out.println("-> TC03: Them san pham vao gio hang thanh cong!");
    }

    @AfterAll
    public static void tearDown() {
        // Đóng trình duyệt sau khi chạy xong hết
        if (driver != null) {
            driver.quit();
        }
    }
}