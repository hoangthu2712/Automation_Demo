package Base;

import Driver.ChromeDriverManager;
import Driver.DriverFactory;
import Driver.DriverManager;
import ExtentReport.ExtentReportManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;

public class BaseTest {
    protected final Logger LOG = LogManager.getLogger(getClass());

    @BeforeSuite
    public void beforeSuite() {
        LOG.info("Starting before suite - initialize extent report");
        //khởi tạo report
        ExtentReportManager.initializeExtentReports();
    }
    
    @BeforeClass
    public void beforeClass() {
        LOG.info("Starting before class - initialize web driver");
        //khởi tạo ChromeDriver
        DriverManager driverManager = new ChromeDriverManager();
        driverManager.createWebDriver();

        //lấy driver từ driverManager và set vào ThreadLocal
        WebDriver driver = driverManager.getDriver();
        DriverFactory.setDriverThreadLocal(driver); //tạo thread riêng cho mỗi luồng để không bị ghi đè kết quả lên nhau
    }

    @BeforeMethod
    public void beforeMethod(Method method) {
        LOG.info("Starting before method - create test in extent report for method: " + method.getName());
        ExtentReportManager.createTest(method.getName());
    }

    @AfterMethod
    public void afterMethod(ITestResult testResult) {
        LOG.info("Starting after method - capture screenshot if test failed for method: " + testResult.getName());
        if (testResult.getStatus() == ITestResult.FAILURE){
            ExtentReportManager.captureScreenshot(DriverFactory.getDriverThreadLocal(), testResult.getTestName());
            ExtentReportManager.fail(testResult.getThrowable().toString()); //ghi log lỗi vào report
        }
    }

    @AfterClass
    public void afterClass() {
        LOG.info("Starting after class - quit web driver");
        WebDriver driver = DriverFactory.getDriverThreadLocal();
        if (driver != null) {
            driver.quit();
        }
        DriverFactory.removeDriverThreadLocal();
    }

    @AfterSuite
    public void afterSuite() {
        LOG.info("Starting after suite - flush extent report");
        //đóng report
        ExtentReportManager.flushReports();
    }
}
