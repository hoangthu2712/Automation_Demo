package testcase.login;

import Base.BaseTest;
import Driver.DriverFactory;
import Pages.CommonDialog;
import Pages.HomePage;
import Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class Login_01_Verify_Successfully extends BaseTest {
    @Test(description = "Verify that user can login successfully with valid credentials")
    public void testValidLogin() {
        String username = "testing141";
        String password = "Carson2309";

        //khởi tạo driver
        WebDriver driver = DriverFactory.getDriverThreadLocal();
        driver.manage().window().maximize();
        driver.get("https://demo1.cybersoft.edu.vn/");

        //khởi tạo page
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        CommonDialog commonDialog = new CommonDialog(driver);

        //truy cập vào login
        homePage.getNavBarComponent().NavigateToLoginPage();

        //nhập dữ liệu
        loginPage.inputLoginUsername(username);
        loginPage.inputLoginPassword(password);
        loginPage.clickBtnLogin();

        //VP1: Kiểm tra đăng nhập thành công
        String recordMessageLogin = commonDialog.getTitleDialog();
        Assert.assertEquals(recordMessageLogin, "Đăng nhập thành công", "Đăng nhập thành công");
    }
}
