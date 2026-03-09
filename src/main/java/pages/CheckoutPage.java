package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckoutPage {

    private WebDriver driver;
    private WaitUtils wait;

    private By firstName = By.id("firstNameInput");
    private By lastName = By.id("lastNameInput");
    private By address = By.id("addressLine1Input");
    private By state = By.id("provinceInput");
    private By postalCode = By.id("postCodeInput");
    private By submitOrder = By.id("checkout-shipping-continue");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public void fillShippingDetails(String fn, String ln, String addr, String st, String zip) {

        wait.waitForVisible(firstName).sendKeys(fn);
        driver.findElement(lastName).sendKeys(ln);
        driver.findElement(address).sendKeys(addr);
        driver.findElement(state).sendKeys(st);
        driver.findElement(postalCode).sendKeys(zip);
    }

    public void submitOrder() {

        wait.waitForClickable(submitOrder).click();

        try {
            Thread.sleep(3000);
        } catch (Exception e) {}
    }
}