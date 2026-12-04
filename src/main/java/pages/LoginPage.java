package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Locators

    private final By usernameInput = By.id("user-name");

    private final By passwordInput = By.id("password");

    private final By loginButton = By.id("login-button");

    private final By errorMessage =
            By.cssSelector("[data-test='error']");

    // Page Methods

    public void openLoginPage() {
        openBaseUrl();
    }

    public void enterUsername(String username) {
        enterText(usernameInput, username);
    }

    public void enterPassword(String password) {
        enterText(passwordInput, password);
    }

    public ProductsPage clickLoginButton() {
        click(loginButton);
        return new ProductsPage(driver);
    }

    // Successful Login

    public ProductsPage loginSuccessfully(
            String username, String password) {

        enterUsername(username);
        enterPassword(password);

        return clickLoginButton();
    }

// Unsuccessful Login

    public LoginPage loginExpectingFailure(
            String username, String password) {

        enterUsername(username);
        enterPassword(password);
        click(loginButton);

        return this;
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isLoginPageDisplayed() {
        return isElementDisplayed(loginButton);
    }
}