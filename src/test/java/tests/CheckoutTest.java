package tests;

import base.BaseTest;
import driver.DriverManager;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;
import pages.CheckoutInformationPage;
import pages.CheckoutOverviewPage;
import pages.CheckoutCompletePage;
import utils.PropertiesReader;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class CheckoutTest extends BaseTest {

    @Test(
            description = "TC15: Verify checkout with empty first name",
            priority = 1
    )
    public void TC15_verifyEmptyFirstName() {

        String username =
                PropertiesReader.getProperty("standard_user");

        String password =
                PropertiesReader.getProperty("password");

        String firstName = "";
        String lastName = "Khan";
        String postalCode = "411014";

        String expectedErrorMessage =
                "Error: First Name is required";

        LoginPage loginPage =
                new LoginPage(DriverManager.getDriver());

        loginPage.openLoginPage();

        ProductsPage productsPage =
                loginPage.loginSuccessfully(username, password);

        productsPage.addProductToCart("Sauce Labs Backpack");

        productsPage.openCart();

        CartPage cartPage =
                new CartPage(DriverManager.getDriver());

        cartPage.clickCheckout();

        CheckoutInformationPage checkoutInformationPage =
                new CheckoutInformationPage(DriverManager.getDriver());

        checkoutInformationPage.enterCheckoutInformation(
                firstName, lastName, postalCode);

        checkoutInformationPage.clickContinue();

        String actualErrorMessage =
                checkoutInformationPage.getErrorMessage();

        Assert.assertEquals(
                actualErrorMessage,
                expectedErrorMessage,
                "Error message mismatch"
        );

        Assert.assertTrue(
                checkoutInformationPage.isCheckoutInformationPageDisplayed(),
                "Checkout should not proceed"
        );
    }


    @Test(
            description = "TC16: Verify checkout with empty last name",
            priority = 2
    )
    public void TC16_verifyEmptyLastName() {

        String username =
                PropertiesReader.getProperty("standard_user");

        String password =
                PropertiesReader.getProperty("password");

        String firstName = "Salman";
        String lastName = "";
        String postalCode = "411014";

        String expectedErrorMessage =
                "Error: Last Name is required";

        LoginPage loginPage =
                new LoginPage(DriverManager.getDriver());

        loginPage.openLoginPage();

        ProductsPage productsPage =
                loginPage.loginSuccessfully(username, password);

        productsPage.addProductToCart("Sauce Labs Backpack");

        productsPage.openCart();

        CartPage cartPage =
                new CartPage(DriverManager.getDriver());

        cartPage.clickCheckout();

        CheckoutInformationPage checkoutInformationPage =
                new CheckoutInformationPage(DriverManager.getDriver());

        checkoutInformationPage.enterCheckoutInformation(
                firstName, lastName, postalCode);

        checkoutInformationPage.clickContinue();

        String actualErrorMessage =
                checkoutInformationPage.getErrorMessage();

        Assert.assertEquals(
                actualErrorMessage,
                expectedErrorMessage,
                "Error message mismatch"
        );

        Assert.assertTrue(
                checkoutInformationPage.isCheckoutInformationPageDisplayed(),
                "Checkout should not proceed"
        );
    }


    @Test(
            description = "TC17: Verify checkout with empty postal code",
            priority = 3
    )
    public void TC17_verifyEmptyPostalCode() {

        String username =
                PropertiesReader.getProperty("standard_user");

        String password =
                PropertiesReader.getProperty("password");

        String firstName = "Hamid";
        String lastName = "Sheikh";
        String postalCode = "";

        String expectedErrorMessage =
                "Error: Postal Code is required";

        LoginPage loginPage =
                new LoginPage(DriverManager.getDriver());

        loginPage.openLoginPage();

        ProductsPage productsPage =
                loginPage.loginSuccessfully(username, password);

        productsPage.addProductToCart("Sauce Labs Backpack");

        productsPage.openCart();

        CartPage cartPage =
                new CartPage(DriverManager.getDriver());

        cartPage.clickCheckout();

        CheckoutInformationPage checkoutInformationPage =
                new CheckoutInformationPage(DriverManager.getDriver());

        checkoutInformationPage.enterCheckoutInformation(
                firstName, lastName, postalCode);

        checkoutInformationPage.clickContinue();

        String actualErrorMessage =
                checkoutInformationPage.getErrorMessage();

        Assert.assertEquals(
                actualErrorMessage,
                expectedErrorMessage,
                "Error message mismatch"
        );

        Assert.assertTrue(
                checkoutInformationPage.isCheckoutInformationPageDisplayed(),
                "Checkout should not proceed"
        );
    }


    @Test(
            description = "TC19: Verify complete checkout and order placement",
            priority = 4
    )
    public void TC19_verifyCompleteCheckout() {

        String username =
                PropertiesReader.getProperty("standard_user");

        String password =
                PropertiesReader.getProperty("password");

        String productOne = "Sauce Labs Backpack";
        String productTwo = "Sauce Labs Bike Light";

        String firstName = "Hamid";
        String lastName = "Sheikh";
        String postalCode = "411014";

        BigDecimal taxRate = new BigDecimal("0.08");

        String expectedConfirmationMessage =
                "Thank you for your order!";

        LoginPage loginPage =
                new LoginPage(DriverManager.getDriver());

        // Login

        loginPage.openLoginPage();

        ProductsPage productsPage =
                loginPage.loginSuccessfully(username, password);

        // Add products

        productsPage.addProductToCart(productOne);
        productsPage.addProductToCart(productTwo);

        Assert.assertEquals(
                productsPage.getCartBadgeCount(),
                2,
                "Cart badge count mismatch"
        );

        // Open cart

        productsPage.openCart();

        CartPage cartPage =
                new CartPage(DriverManager.getDriver());

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                2,
                "Cart item count mismatch"
        );

        // Enter checkout information

        cartPage.clickCheckout();

        CheckoutInformationPage checkoutInformationPage =
                new CheckoutInformationPage(DriverManager.getDriver());

        checkoutInformationPage.enterCheckoutInformation(
                firstName, lastName, postalCode);

        checkoutInformationPage.clickContinue();

        CheckoutOverviewPage checkoutOverviewPage =
                new CheckoutOverviewPage(DriverManager.getDriver());

        Assert.assertTrue(
                checkoutOverviewPage.isCheckoutOverviewPageDisplayed(),
                "Checkout overview page is not displayed"
        );

        // Verify products

        List<String> actualProducts =
                checkoutOverviewPage.getProductNames();

        Assert.assertEquals(actualProducts.size(), 2);

        Assert.assertTrue(actualProducts.contains(productOne));

        Assert.assertTrue(actualProducts.contains(productTwo));

        // Verify item total

        List<BigDecimal> productPrices =
                checkoutOverviewPage.getProductPrices();

        BigDecimal expectedItemTotal = BigDecimal.ZERO;

        for (BigDecimal price : productPrices) {

            expectedItemTotal = expectedItemTotal.add(price);
        }

        BigDecimal actualItemTotal =
                checkoutOverviewPage.getItemTotal();

        Assert.assertEquals(
                actualItemTotal.compareTo(expectedItemTotal),
                0,
                "Item total mismatch"
        );

        // Verify tax

        BigDecimal expectedTax =
                expectedItemTotal.multiply(taxRate)
                        .setScale(2, RoundingMode.HALF_UP);

        BigDecimal actualTax =
                checkoutOverviewPage.getTax();

        Assert.assertEquals(
                actualTax.compareTo(expectedTax),
                0,
                "Tax calculation mismatch"
        );

        // Verify final total

        BigDecimal expectedTotal =
                actualItemTotal.add(actualTax);

        BigDecimal actualTotal =
                checkoutOverviewPage.getTotal();

        Assert.assertEquals(
                actualTotal.compareTo(expectedTotal),
                0,
                "Final total mismatch"
        );

        // Place order

        checkoutOverviewPage.clickFinish();

        CheckoutCompletePage checkoutCompletePage =
                new CheckoutCompletePage(DriverManager.getDriver());

        String actualConfirmationMessage =
                checkoutCompletePage.getConfirmationMessage();

        Assert.assertEquals(
                actualConfirmationMessage,
                expectedConfirmationMessage,
                "Order confirmation message mismatch"
        );

        // Verify empty cart

        Assert.assertTrue(
                checkoutCompletePage.isCartBadgeInvisible(),
                "Cart badge is still displayed"
        );

        checkoutCompletePage.openCart();

        Assert.assertTrue(
                cartPage.isCartPageDisplayed(),
                "Cart page is not displayed"
        );

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                0,
                "Cart is not empty after order placement"
        );
    }
}