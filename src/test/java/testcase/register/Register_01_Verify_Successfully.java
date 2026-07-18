package testcase.register;

import Pages.CommonDialog;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.RegisterPage;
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

public class Register_01_Verify_Successfully {

    //Gọi testNG ra (có testNG rồi thì sau này ko cần gọi hàm main ra nữa)
    //@Test: gọi là 1 annotation
    @Test(description = "Kiểm tra đăng ký thành công với dữ liệu hợp lệ")
    public void testValidRegister() {
        //b1: khởi tạo webdriver, chrome option, đi tới trang web, tạo wait
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://demo1.cybersoft.edu.vn/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //b3: ấn button Đăng ký
//        By byRegisterbtn = By.xpath("//h3[text()='Đăng Ký']");
//        WebElement btnRegister = wait.until(ExpectedConditions.elementToBeClickable(byRegisterbtn));
//        btnRegister.click();

        //Tạo account random
        String account = UUID.randomUUID().toString();
        String email = account + "@gmail.com";

        //b4: nhập dữ liệu vào form đăng ký
//        By byInputUsername = By.id("taiKhoan");
//        WebElement inputUsername = wait.until(ExpectedConditions.visibilityOfElementLocated(byInputUsername));
//        inputUsername.sendKeys(account);
//
//        By byInputPassword = By.id("matKhau");
//        WebElement inputPassword = wait.until(ExpectedConditions.visibilityOfElementLocated(byInputPassword));
//        inputPassword.sendKeys("Sieus@0vutru");
//
//        By byConfirmPassword = By.id("confirmPassWord");
//        WebElement inputConfirmPassword = wait.until(ExpectedConditions.visibilityOfElementLocated(byConfirmPassword));
//        inputConfirmPassword.sendKeys("Sieus@0vutru");
//
//        By byInputFullname = By.id("hoTen");
//        WebElement inputFullname = wait.until(ExpectedConditions.visibilityOfElementLocated(byInputFullname));
//        inputFullname.sendKeys("Trịnh An Thành");
//
//        By byInputEmail = By.id("email");
//        WebElement inputEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(byInputEmail));
//        inputEmail.sendKeys(email);

        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);
        CommonDialog commonDialog = new CommonDialog(driver);

        //đi vào trang Đăng ký
        homePage.getNavBarComponent().NavigateToRegisterPage();

        registerPage.inputUsername(account, 5);
        registerPage.inputPassword("Sieus@0vutru", 5);
        registerPage.inputConfirmPassword("Sieus@0vutru", 10);
        registerPage.inputHoTen("Trịnh An Thành", 5);
        registerPage.inputEmail(email, 10);
        registerPage.clickBtnRegister(10);

        //b5: ấn nút đăng ký
        By bySignUpbtn = By.xpath("//button[@type='submit']");
        WebElement btnSignUpClick = wait.until(ExpectedConditions.elementToBeClickable(bySignUpbtn));
        btnSignUpClick.click();

        //VP1 (Verify point): kiểm tra đăng ký thành công
        String recordMessageRegister = commonDialog.getTitleDialog();

//        if (labelSuccess.getText().equals("Đăng ký thành công")){
//            System.out.println("VP1: Đăng ký thành công - PASSED");
//        } else {
//            System.out.println("VP1: Đăng ký không thành công - FAILED");
//        }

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

//        By byClosebtn = By.xpath("//button[text()='Đóng']");
//        WebElement btnClose = wait.until(ExpectedConditions.elementToBeClickable(byClosebtn));
//        btnClose.click();

        commonDialog.clickBtnCloseDialog();

        //VP2: Check login thành công sau khi đăng ký
        homePage.getNavBarComponent().NavigateToLoginPage();

//        By byLoginbtn = By.xpath("//h3[text()='Đăng Nhập']");
//        WebElement btnLoginClick = wait.until(ExpectedConditions.elementToBeClickable(byLoginbtn));
//        btnLoginClick.click();

//        By byInputAccount = By.id("taiKhoan");
//        WebElement inputAccount = wait.until(ExpectedConditions.visibilityOfElementLocated(byInputAccount));
//        inputAccount.sendKeys(account);
//
//        By byInputPasswordLogin = By.id("matKhau");
//        WebElement inputPasswordLogin = wait.until(ExpectedConditions.visibilityOfElementLocated(byInputPasswordLogin));
//        inputPasswordLogin.sendKeys("Sieus@0vutru");
//
//        By byLoginbtnSubmit = By.xpath("//span[text()='Đăng nhập']");
//        WebElement btnLoginSubmit = wait.until(ExpectedConditions.elementToBeClickable(byLoginbtnSubmit));
//        btnLoginSubmit.click();

        //nhập dữ liệu vào form login
        loginPage.inputLoginUsername(account);
        loginPage.inputLoginPassword("Sieus@0vutru");
        loginPage.clickBtnLogin();

        String recordLoginMessage = commonDialog.getTitleDialog();

//        By byLabelLoginSuccess = By.xpath("//h2[text()='Đăng nhập thành công']");
//        WebElement labelLoginSuccess = wait.until(ExpectedConditions.visibilityOfElementLocated(byLabelLoginSuccess));
//        String recordLoginMessage = labelLoginSuccess.getText();

//        if (labelLoginSuccess.getText().equals("Đăng nhập thành công")){
//            System.out.println("VP2: Đăng nhập thành công - PASSED");
//        } else {
//            System.out.println("VP2: Đăng nhập không thành công - FAILED");
//        }

        Assert.assertEquals(recordLoginMessage, "Đăng nhập thành công", "VP2: Đăng nhập thành công");

        driver.quit();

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

    //Test GitHub
}
