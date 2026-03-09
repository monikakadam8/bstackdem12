package utils;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.*;

import tests.BaseTest;

public class ExtentListener implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {

        BaseTest.test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        BaseTest.test.fail(result.getThrowable());

        WebDriver driver = BaseTest.driver;

        String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getName());

        try {
            BaseTest.test.addScreenCaptureFromPath(screenshotPath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        BaseTest.test.skip("Test Skipped");
    }
}