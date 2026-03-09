package tests;

import java.lang.reflect.Method;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import org.testng.ITestResult;
import com.aventstack.extentreports.*;
import utils.ConfigReader;
import utils.WebDriverFactory;
import utils.ExtentManager;
public class BaseTest {
   
    
	public static WebDriver driver;
	protected static ExtentReports extent;
	public static ExtentTest test;
    @BeforeSuite
    public void initReport() {
        extent = ExtentManager.getInstance();
    }
    @BeforeMethod
    public void setup(Method method) {

        test = extent.createTest(method.getName());

        driver = WebDriverFactory.createDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(ConfigReader.get("url"));

        try {
            Thread.sleep(3000);
        } catch (Exception e) {}
    }
    @AfterMethod
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {

            String screenshotPath = utils.ScreenshotUtil.captureScreenshot(driver, result.getName());

            test.fail(result.getThrowable());
            test.addScreenCaptureFromPath(screenshotPath);
        }

        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void flushReport() {

        extent.flush();
    }
}


