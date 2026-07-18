package Pages;

import Base.BasePage;
import constants.TimeOutConstant;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends CommonPage {
    private By byInputLoginUsername = By.id("taiKhoan");
    private By byInputLoginPassword = By.id("matKhau");
    private By btnClickLogin = By.xpath("//button[@type='submit']");

    private WebDriver driver;

    //constructor khởi tạo
    public LoginPage(WebDriver driver){
        super(driver);
    }

    //các method tương tác với page
    public void inputLoginUsername (String username){
        inputLoginUsername(username, TimeOutConstant.TIME_OUT_DEFAULT);
    }
    public void inputLoginUsername (String username, long timeOutInSec){
        inputText(byInputLoginUsername, username, timeOutInSec);
    }

    public void inputLoginPassword (String password){
        inputLoginPassword(password, TimeOutConstant.TIME_OUT_DEFAULT);
    }

    public void inputLoginPassword (String password, long timeOutInSec){
        inputText(byInputLoginPassword, password, timeOutInSec);
    }

    public void clickBtnLogin (){
        clickBtnLogin(TimeOutConstant.TIME_OUT_DEFAULT);
    }

    public void clickBtnLogin (long timeOutInSec){
        clickBtn(btnClickLogin, timeOutInSec);
    }
}
