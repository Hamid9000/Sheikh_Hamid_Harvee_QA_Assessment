package tests;

import base.BaseTest;
import driver.DriverManager;
import pages.LoginPage;
import pages.ProductsPage;
import utils.PropertiesReader;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductsTest extends BaseTest {

    @Test(
            description = "TC07: Verify product sorting by price low to high",
            priority = 1
    )
    public void TC07_sortPriceLowToHigh() {

        String username =
                PropertiesReader.getProperty("standard_user");

        String password =
                PropertiesReader.getProperty("password");

        LoginPage loginPage =
                new LoginPage(DriverManager.getDriver());

        // Login with valid credentials

        loginPage.openLoginPage();

        ProductsPage productsPage =
                loginPage.loginSuccessfully(username, password);

        // Prepare expected sorted prices

        List<Double> expectedPrices =
                new ArrayList<>(productsPage.getAllProductPrices());

        Collections.sort(expectedPrices);

        // Sort products by price low to high

        productsPage.sortProducts("Price (low to high)");

        // Get actual sorted prices

        List<Double> actualPrices =
                productsPage.getAllProductPrices();

        // Verify sorting

        Assert.assertEquals(
                actualPrices,
                expectedPrices,
                "Products are not sorted by price low to high"
        );
    }


    @Test(
            description = "TC08: Verify product sorting by price high to low",
            priority = 2
    )
    public void TC08_sortPriceHighToLow() {

        String username =
                PropertiesReader.getProperty("standard_user");

        String password =
                PropertiesReader.getProperty("password");

        LoginPage loginPage =
                new LoginPage(DriverManager.getDriver());

        // Login with valid credentials

        loginPage.openLoginPage();

        ProductsPage productsPage =
                loginPage.loginSuccessfully(username, password);

        // Prepare expected sorted prices

        List<Double> expectedPrices =
                new ArrayList<>(productsPage.getAllProductPrices());

        expectedPrices.sort(Collections.reverseOrder());

        // Sort products by price high to low

        productsPage.sortProducts("Price (high to low)");

        // Get actual sorted prices

        List<Double> actualPrices =
                productsPage.getAllProductPrices();

        // Verify sorting

        Assert.assertEquals(
                actualPrices,
                expectedPrices,
                "Products are not sorted by price high to low"
        );
    }
}