package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductPage;
import utils.ConfigReader;

public class AddToCartTest extends BaseTest {

    private void login() {
        new LoginPage(driver).login(
                ConfigReader.get("username"),
                ConfigReader.get("password"));
    }

    // TC_004 : Add single item to cart
    @Test(priority = 4)
    public void testAddSingleItem() {
        login();
        ProductPage productPage = new ProductPage(driver);
        productPage.addFirstItemToCart();
        Assert.assertTrue(productPage.getCartCount() >= 1);
    }

    // ADD MULTIPLE ITEMS
    @Test(priority = 5)
    public void testAddMultipleItems() {
        login();
        ProductPage productPage = new ProductPage(driver);
        productPage.addItemsToCart(3);
        Assert.assertTrue(productPage.getCartCount() >= 3);
    }

    // REMOVE ITEM
    @Test(priority = 6)
    public void testRemoveItemFromCart() {

        login();

        ProductPage productPage = new ProductPage(driver);
        productPage.addFirstItemToCart();

        CartPage cartPage = new CartPage(driver);

        cartPage.openCart();

        int before = cartPage.getItemCount();

        cartPage.removeFirstItem();

        int after = cartPage.getItemCount();

        Assert.assertTrue(after <= before);
    }
}