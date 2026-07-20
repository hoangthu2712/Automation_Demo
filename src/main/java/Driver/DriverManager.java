package Driver;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public abstract class DriverManager {
    //thuộc tính
    protected WebDriver driver; //nếu là private thì cần có phương thức lấy ra (getDriver)

    public WebDriver getDriver(){
        return this.driver;
    }

    //phương thức khởi tạo Driver
    public abstract void createWebDriver();

}
