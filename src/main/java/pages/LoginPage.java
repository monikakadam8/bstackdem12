package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;
public class LoginPage {
    private WebDriver driver;
    private WaitUtils wait;
    // Locators
    private By signInBtn = By.id("signin");
    private By usernameField = By.cssSelector("#react-select-2-input");
    private By passwordField = By.cssSelector("#react-select-3-input");
    private By loginBtn = By.id("login-btn");
    private By errorMsg = By.cssSelector(".api-error");
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }
    // Click sign in
    public void clickSignIn() {
        wait.waitForClickable(signInBtn).click();
    }
    // Enter username
    public void enterUsername(String username) {
        wait.waitForVisible(usernameField).sendKeys(username);
        driver.findElement(usernameField).sendKeys(Keys.ENTER);
    }
    // Enter password
    public void enterPassword(String password) {
        wait.waitForVisible(passwordField).sendKeys(password);
        driver.findElement(passwordField).sendKeys(Keys.ENTER);
    }
    // Click login button
    public void clickLogin() {
        wait.waitForClickable(loginBtn).click();
    }
    // Complete login flow
    public void login(String username, String password) {
        clickSignIn();
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
    // Get error message for invalid login
    public String getErrorMessage() {
        return wait.waitForVisible(errorMsg).getText();
    }
}