package tests;

import base.BaseTest;
import driver.DriverManager;
import pages.LoginPage;
import pages.ProductsPage;
import utils.PropertiesReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(
            description = "TC01: Verify login with valid credentials",
            priority = 1
    )
    public void TC01_validLogin() {

        String username =
                PropertiesReader.getProperty("standard_user");

        String password =
                PropertiesReader.getProperty("password");

        String expectedPageTitle = "Products";

        LoginPage loginPage =
                new LoginPage(DriverManager.getDriver());

        loginPage.openLoginPage();

        ProductsPage productsPage =
                loginPage.loginSuccessfully(username, password);

        Assert.assertTrue(
                productsPage.isProductsPageDisplayed(),
                "Products page is not displayed"
        );

        String actualPageTitle =
                productsPage.getPageTitle();

        Assert.assertEquals(
                actualPageTitle,
                expectedPageTitle,
                "Page title mismatch"
        );
    }


    @Test(
            description = "TC02: Verify login with locked-out user",
            priority = 1
    )
    public void TC02_lockedUserLogin() {

        String username =
                PropertiesReader.getProperty("locked_out_user");

        String password =
                PropertiesReader.getProperty("password");

        String expectedErrorMessage =
                "Epic sadface: Sorry, this user has been locked out.";

        LoginPage loginPage =
                new LoginPage(DriverManager.getDriver());

        loginPage.openLoginPage();

        loginPage.loginExpectingFailure(username, password);

        String actualErrorMessage =
                loginPage.getErrorMessage();

        Assert.assertEquals(
                actualErrorMessage,
                expectedErrorMessage,
                "Error message mismatch"
        );

        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Login page is not displayed"
        );
    }


    @Test(
            description = "TC22: Verify direct access to Products page after logout",
            priority = 1
    )
    public void TC22_verifyUnauthorizedAccess() {

        String username =
                PropertiesReader.getProperty("standard_user");

        String password =
                PropertiesReader.getProperty("password");

        String baseUrl =
                PropertiesReader.getProperty("base_url");

        String expectedErrorMessage =
                "Epic sadface: You can only access '/inventory.html' when you are logged in.";

        LoginPage loginPage =
                new LoginPage(DriverManager.getDriver());

        // Login and logout

        loginPage.openLoginPage();

        ProductsPage productsPage =
                loginPage.loginSuccessfully(username, password);

        productsPage.logout();

        // Directly access Products page

        loginPage.openPage(baseUrl + "inventory.html");

        // Verify redirection to Login page

        Assert.assertEquals(
                loginPage.getCurrentUrl(),
                baseUrl,
                "Unauthorized access is not blocked"
        );

        // Verify error message

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                expectedErrorMessage,
                "Error message mismatch"
        );
    }}