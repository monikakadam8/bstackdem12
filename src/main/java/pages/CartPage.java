package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;
import java.util.List;
public class CartPage {
    private WebDriver driver;
    private WaitUtils wait;
    private By cartIcon = By.cssSelector(".bag");
    private By cartItems = By.cssSelector(".bag-item");
    private By removeButtons = By.cssSelector(".remove-btn");
    private By checkoutBtn = By.cssSelector(".buy-btn");
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }
    public void openCart() {
        wait.waitForClickable(cartIcon).click();
        try {
            Thread.sleep(800);
        } catch (Exception e) {}
    }
    public int getItemCount() {
        List<WebElement> items = driver.findElements(cartItems);
        return items.size();
    }
    public void removeFirstItem() {
        List<WebElement> removeBtns = driver.findElements(removeButtons);
        if (!removeBtns.isEmpty()) {
            removeBtns.get(0).click();
            try {
                Thread.sleep(800);
            } catch (Exception e) {}
        }
    }
    public void clickCheckout() {
        wait.waitForClickable(checkoutBtn).click();
        try {
            Thread.sleep(3000);
        } catch (Exception e) {}
    }
}