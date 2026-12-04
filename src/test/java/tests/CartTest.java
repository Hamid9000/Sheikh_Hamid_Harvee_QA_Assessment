package tests;

import base.BaseTest;
import driver.DriverManager;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;
import utils.PropertiesReader;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class CartTest extends BaseTest {

    @Test(
            description = "TC12: Verify adding two products and removing one product from the cart",
            priority = 1
    )
    public void TC12_verifyCartOperations() {

        String username =
                PropertiesReader.getProperty("standard_user");

        String password =
                PropertiesReader.getProperty("password");

        String productOne = "Sauce Labs Backpack";
        String productTwo = "Sauce Labs Bike Light";

        LoginPage loginPage =
                new LoginPage(DriverManager.getDriver());

        // Login with valid credentials

        loginPage.openLoginPage();

        ProductsPage productsPage =
                loginPage.loginSuccessfully(username, password);

        // Add two products to the cart

        productsPage.addProductToCart(productOne);
        productsPage.addProductToCart(productTwo);

        // Verify cart badge count

        int expectedCartCount = 2;

        int actualCartCount =
                productsPage.getCartBadgeCount();

        Assert.assertEquals(
                actualCartCount,
                expectedCartCount,
                "Cart badge count mismatch after adding products"
        );

        // Open cart page

        productsPage.openCart();

        CartPage cartPage =
                new CartPage(DriverManager.getDriver());

        Assert.assertTrue(
                cartPage.isCartPageDisplayed(),
                "Cart page is not displayed"
        );

        // Verify cart item count

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                expectedCartCount,
                "Cart item count mismatch"
        );

        // Verify both products are present

        Assert.assertTrue(
                cartPage.isProductPresentInCart(productOne),
                "First product is missing from the cart"
        );

        Assert.assertTrue(
                cartPage.isProductPresentInCart(productTwo),
                "Second product is missing from the cart"
        );

        // Remove first product from the cart

        cartPage.removeProduct(productOne);

        // Verify updated cart badge count

        expectedCartCount = 1;

        actualCartCount =
                cartPage.getCartBadgeCount();

        Assert.assertEquals(
                actualCartCount,
                expectedCartCount,
                "Cart badge count mismatch after removing product"
        );

        // Verify updated cart item count

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                expectedCartCount,
                "Cart item count mismatch after removal"
        );

        // Verify removed product is not present

        Assert.assertFalse(
                cartPage.isProductPresentInCart(productOne),
                "Removed product is still present in the cart"
        );

        // Verify remaining product

        List<String> expectedProducts =
                List.of(productTwo);

        List<String> actualProducts =
                cartPage.getCartProductNames();

        Assert.assertEquals(
                actualProducts,
                expectedProducts,
                "Remaining cart product mismatch"
        );
    }
}