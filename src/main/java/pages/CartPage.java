package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    private final By pageTitle =
            By.cssSelector(".title");

    private final By cartItems =
            By.cssSelector(".cart_item");

    private final By productNames =
            By.cssSelector(".inventory_item_name");

    private final By cartBadge =
            By.cssSelector(".shopping_cart_badge");

    private final By checkoutButton =
            By.id("checkout");

    private final By continueShoppingButton =
            By.id("continue-shopping");

    // Dynamic Locator
    private By removeButton(String productName) {
        return By.xpath(
                "//div[@class='cart_item']" +
                        "[.//div[@class='inventory_item_name' " +
                        "and text()='" + productName + "']]" +
                        "//button[text()='Remove']");
    }

    // Page Methods
    public String getPageTitle() {
        return getText(pageTitle);
    }

    public boolean isCartPageDisplayed() {
        return isElementDisplayed(checkoutButton);
    }

    public List<String> getCartProductNames() {

        List<String> names = new ArrayList<>();

        for (WebElement element :
                driver.findElements(productNames)) {

            names.add(element.getText());
        }

        return names;
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public int getCartBadgeCount() {

        if (driver.findElements(cartBadge).isEmpty()) {
            return 0;
        }

        return Integer.parseInt(getText(cartBadge));
    }

    public boolean isProductPresentInCart(String productName) {
        return getCartProductNames().contains(productName);
    }

    public void removeProduct(String productName) {
        click(removeButton(productName));
    }

    public boolean isCartEmpty() {
        return isElementInvisible(cartItems);
    }

    public boolean isCartBadgeInvisible() {
        return isElementInvisible(cartBadge);
    }

    public void clickCheckout() {
        click(checkoutButton);
    }

    public void clickContinueShopping() {
        click(continueShoppingButton);
    }
}