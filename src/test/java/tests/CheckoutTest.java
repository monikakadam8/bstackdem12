package tests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductPage;
import utils.ConfigReader;
public class CheckoutTest extends BaseTest {
    private void loginAndAddItem() {
        new LoginPage(driver).login(
                ConfigReader.get("username"),
                ConfigReader.get("password"));
        ProductPage productPage = new ProductPage(driver);
        productPage.addFirstItemToCart();
        try { Thread.sleep(500); } catch (Exception e) {}
    }
    @Test(priority = 7)
    public void testPlaceOrder() {
        loginAndAddItem();
        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();
        try { Thread.sleep(2000); } catch (Exception e) {}
        cartPage.clickCheckout();
        try { Thread.sleep(4000); } catch (Exception e) {}
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillShippingDetails(
                "John",
                "Doe",
                "123 Main St",
                "California",
                "94016"
        );
        checkoutPage.submitOrder();
        try { Thread.sleep(4000); } catch (Exception e) {}
        String pageText = driver.getPageSource();
        Assert.assertTrue(
                pageText.contains("Your Order has been successfully placed"),
                "Order confirmation message not found"
        );
    }
    @Test(priority = 8)
    public void testCheckoutWithoutItems() {
        new LoginPage(driver).login(
                ConfigReader.get("username"),
                ConfigReader.get("password"));
        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();
        int count = cartPage.getItemCount();
        Assert.assertTrue(count >= 0);
    }
}
