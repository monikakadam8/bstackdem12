package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;
public class LoginTest extends BaseTest {
	// TC_001 : Valid Login
    @Test(priority = 1)
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
                ConfigReader.get("username"),
                ConfigReader.get("password"));
        try {Thread.sleep(2000);
        } catch (Exception e) {}
        boolean loggedIn =
                driver.findElements(By.cssSelector(".shelf-item")).size() > 0;
        Assert.assertTrue(loggedIn, "Login failed");
    }
 // TC_002 : Invalid Login
    @Test(priority = 2)
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wrong", "wrong");
        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Invalid"));
    }
 // TC_003 : Empty Login
    @Test(priority = 3 )
    public void testEmptyLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");
        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Invalid"));
    }}
