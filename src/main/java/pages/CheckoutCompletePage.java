package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    // Locators
    private final By pageTitle =
            By.cssSelector(".title");

    private final By confirmationMessage =
            By.cssSelector(".complete-header");

    private final By confirmationDescription =
            By.cssSelector(".complete-text");

    private final By backHomeButton =
            By.id("back-to-products");

    private final By cartBadge =
            By.cssSelector(".shopping_cart_badge");

    private final By cartLink =
            By.cssSelector(".shopping_cart_link");

    // Page Methods
    public String getPageTitle() {
        return getText(pageTitle);
    }

    public String getConfirmationMessage() {
        return getText(confirmationMessage);
    }

    public String getConfirmationDescription() {
        return getText(confirmationDescription);
    }

    public boolean isOrderConfirmationDisplayed() {
        return isElementDisplayed(confirmationMessage);
    }

    public boolean isCartBadgeInvisible() {
        return isElementInvisible(cartBadge);
    }

    public void clickBackHome() {
        click(backHomeButton);
    }

    public void openCart() {
        click(cartLink);
    }
}