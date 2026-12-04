package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class ProductsPage extends BasePage {

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    private final By pageTitle =
            By.cssSelector(".title");

    private final By sortDropdown =
            By.cssSelector(".product_sort_container");

    private final By productNames =
            By.cssSelector(".inventory_item_name");

    private final By productPrices =
            By.cssSelector(".inventory_item_price");

    private final By cartBadge =
            By.cssSelector(".shopping_cart_badge");

    private final By cartLink =
            By.cssSelector(".shopping_cart_link");

    private final By menuButton =
            By.id("react-burger-menu-btn");

    private final By logoutLink =
            By.id("logout_sidebar_link");

    // Dynamic Locators
    private By addToCartButton(String productName) {

        return By.xpath(
                "//div[contains(@class,'inventory_item')]" +
                        "[.//div[@data-test='inventory-item-name' " +
                        "and normalize-space()='" + productName + "']]" +
                        "//button[normalize-space()='Add to cart']"
        );
    }

    private By removeButton(String productName) {
        return By.xpath(
                "//div[@class='inventory_item']" +
                        "[.//div[@class='inventory_item_name' " +
                        "and text()='" + productName + "']]" +
                        "//button[text()='Remove']");
    }

    // Page Methods
    public String getPageTitle() {
        return getText(pageTitle);
    }

    public boolean isProductsPageDisplayed() {
        return isElementDisplayed(sortDropdown);
    }

    public void sortProducts(String sortOption) {
        selectByVisibleText(sortDropdown, sortOption);
    }

    public List<String> getAllProductNames() {

        List<String> names = new ArrayList<>();

        for (WebElement element : getElements(productNames)) {
            names.add(element.getText());
        }

        return names;
    }

    public List<Double> getAllProductPrices() {

        List<Double> prices = new ArrayList<>();

        for (WebElement element : getElements(productPrices)) {

            String price = element.getText().replace("$", "");

            prices.add(Double.parseDouble(price));
        }

        return prices;
    }

    public void addProductToCart(String productName) {
        click(addToCartButton(productName));
    }

    public void removeProductFromCart(String productName) {
        click(removeButton(productName));
    }

    public int getCartBadgeCount() {

        if (driver.findElements(cartBadge).isEmpty()) {
            return 0;
        }

        return Integer.parseInt(getText(cartBadge));
    }

    public boolean isCartBadgeInvisible() {
        return isElementInvisible(cartBadge);
    }

    public void openCart() {
        click(cartLink);
    }

    public void logout() {
        click(menuButton);
        click(logoutLink);
    }

    public void openProductsPage() {
        openPage(
                utils.PropertiesReader.getProperty("base_url")
                        + "inventory.html");
    }
}