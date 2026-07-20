package testcase.register;

import Base.BaseTest;
import Driver.DriverFactory;
import ExtentReport.ExtentReportManager;
import Pages.CommonDialog;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.RegisterPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.time.temporal.IsoFields;
import java.util.UUID;

public class Register_01_Verify_Successfully extends BaseTest {

    //Gọi testNG ra (có testNG rồi thì sau này ko cần gọi hàm main ra nữa)
    //@Test: gọi là 1 annotation
    @Test(description = "Kiểm tra đăng ký thành công với dữ liệu hợp lệ")
    public void testValidRegister() {
        //b1: khởi tạo webdriver, chrome option, đi tới trang web, tạo wait
        WebDriver driver = DriverFactory.getDriverThreadLocal();
        driver.manage().window().maximize();

        ExtentReportManager.info("Truy cập vào trang https://demo1.cybersoft.edu.vn/"); //để lại cmt vào trong report
        LOG.info("Truy cập vào trang https://demo1.cybersoft.edu.vn/");
        driver.get("https://demo1.cybersoft.edu.vn/");

        //Tạo account random
        String account = UUID.randomUUID().toString();
        String email = account + "@gmail.com";

        //khởi tạo page
        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);
        CommonDialog commonDialog = new CommonDialog(driver);

        //đi vào trang Đăng ký
        ExtentReportManager.info("Truy cập vào trang đăng ký");
        LOG.info("Truy cập vào trang đăng ký");
        homePage.getNavBarComponent().NavigateToRegisterPage();

        //nhập dữ liệu vào form đăng ký
        ExtentReportManager.info("Nhập dữ liệu hợp lệ vào form đăng ký");
        ExtentReportManager.info("Nhập dữ liệu hợp lệ cho username: " + account);
        LOG.info("Nhập dữ liệu hợp lệ cho username: " + account);
        registerPage.inputUsername(account, 5);

        ExtentReportManager.info("Nhập dữ liệu hợp lệ cho password: Sieus@0vutru");
        LOG.info("Nhập dữ liệu hợp lệ cho password: Sieus@0vutru");
        registerPage.inputPassword("Sieus@0vutru", 5);

        ExtentReportManager.info("Nhập dữ liệu hợp lệ cho confirm password: Sieus@0vutru");
        LOG.info("Nhập dữ liệu hợp lệ cho confirm password: Sieus@0vutru");
        registerPage.inputConfirmPassword("Sieus@0vutru", 10);

        ExtentReportManager.info("Nhập dữ liệu hợp lệ cho họ tên: Trịnh An Thành");
        LOG.info("Nhập dữ liệu hợp lệ cho họ tên: Trịnh An Thành");
        registerPage.inputHoTen("Trịnh An Thành", 5);

        ExtentReportManager.info("Nhập dữ liệu hợp lệ cho email: " + email);
        LOG.info("Nhập dữ liệu hợp lệ cho email: " + email);
        registerPage.inputEmail(email, 10);

        ExtentReportManager.info("Nhấn vào nút đăng ký");
        LOG.info("Nhấn vào nút đăng ký");
        registerPage.clickBtnRegister(10);

        //VP1 (Verify point): kiểm tra đăng ký thành công
        ExtentReportManager.info("VP1: Kiểm tra đăng ký thành công với message hiển thị trên dialog");
        LOG.info("VP1: Kiểm tra đăng ký thành công với message hiển thị trên dialog");
        String recordMessageRegister = commonDialog.getTitleDialog();

        //HARD ASSERT
        //khai báo hard assert
        //cú pháp: Assert.assertEquals(actual, expected, message)
        //actual: giá trị thực tế sau khi chạy test
        //expected: giá trị mong đợi (đã được define trước)
        //message: thông báo khi testcase thất bại (ko bắt buộc)

        //PASS
        Assert.assertEquals(recordMessageRegister, "Đăng ký thành công", "VP1: Đăng ký thành công");

        //FAIL
        //Assert.assertEquals(recordMessageRegister, "Đăng ký thành công!", "VP1: Đăng ký thành công - MESSAGE DOES NOT MATCH");

        //SOFT ASSERT
        //khai báo soft assert
        //cú pháp: Assert.assertEquals(actual, expected, message)
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertEquals(recordMessageRegister, "Đăng ký thành công", "VP1: Đăng ký thành công");
//
//        softAssert.assertAll();//Quan trọng: bắt buộc khi khởi tạo softAssert thì phải đóng lại ở cuối để tổng hợp kết quả


        commonDialog.clickBtnCloseDialog();

        //VP2: Check login thành công sau khi đăng ký
        ExtentReportManager.info("VP2: Kiểm tra đăng nhập thành công sau khi đăng ký với message hiển thị trên dialog");
        LOG.info("VP2: Kiểm tra đăng nhập thành công sau khi đăng ký với message hiển thị trên dialog");
        homePage.getNavBarComponent().NavigateToLoginPage();

        //nhập dữ liệu vào form login
        ExtentReportManager.info("Nhập dữ liệu hợp lệ vào form đăng nhập");
        LOG.info("Nhập dữ liệu hợp lệ vào form đăng nhập");
        loginPage.inputLoginUsername(account);
        loginPage.inputLoginPassword("Sieus@0vutru");
        loginPage.clickBtnLogin();

        String recordLoginMessage = commonDialog.getTitleDialog();

        Assert.assertEquals(recordLoginMessage, "Đăng nhập thành công", "VP2: Đăng nhập thành công");
    }

    //Ví dụ khác
//    @Test(description = "Kiểm tra đăng ký thất bại với dữ liệu không hợp lệ")
//    public void testInvalidRegister() {
//        Assert.assertTrue(true, "String message");
//    }

    //assert: có 2 loại là hard assert và soft assert
    //hard assert: run đến khi gặp failed thì dừng
    //sort assert: dù gặp failed vẫn đi tiếp
    //-->: tùy thuộc vào logic test đoạn sau có phụ thuộc vào đoạn trước bị failed không,
    //nếu có phụ thuộc thì dùng hard assert, nếu không phụ thuộc thì dùng soft assert
    //Ví dụ: line 77

}
