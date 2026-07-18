package Pages;

import Base.BasePage;
import components.FooterComponent;
import components.NavBarComponent;
import org.openqa.selenium.WebDriver;

public class CommonPage extends BasePage {

    private NavBarComponent navBarComponent;
    private FooterComponent footerComponent;

    //khởi tạo constructor
    public CommonPage(WebDriver driver){
        super(driver);
        this.navBarComponent = new NavBarComponent(driver);
    }

    public NavBarComponent getNavBarComponent(){
        return navBarComponent;
    }

    public FooterComponent getFooterComponent(){
        return footerComponent;
    }
}
