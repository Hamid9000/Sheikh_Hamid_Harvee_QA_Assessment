package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CheckoutOverviewPage extends BasePage {

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    private final By pageTitle =
            By.cssSelector(".title");

    private final By productNames =
            By.cssSelector(".inventory_item_name");

    private final By productPrices =
            By.cssSelector(".inventory_item_price");

    private final By itemTotal =
            By.cssSelector(".summary_subtotal_label");

    private final By tax =
            By.cssSelector(".summary_tax_label");

    private final By total =
            By.cssSelector(".summary_total_label");

    private final By finishButton =
            By.id("finish");

    private final By cancelButton =
            By.id("cancel");

    // Page Methods
    public String getPageTitle() {
        return getText(pageTitle);
    }

    public boolean isCheckoutOverviewPageDisplayed() {
        return isElementDisplayed(finishButton);
    }

    public List<String> getProductNames() {

        List<String> names = new ArrayList<>();

        for (WebElement element : getElements(productNames)) {
            names.add(element.getText());
        }

        return names;
    }

    public List<BigDecimal> getProductPrices() {

        List<BigDecimal> prices = new ArrayList<>();

        for (WebElement element : getElements(productPrices)) {

            String price = element.getText().replace("$", "");

            prices.add(new BigDecimal(price));
        }

        return prices;
    }

    public BigDecimal getItemTotal() {
        return extractAmount(getText(itemTotal));
    }

    public BigDecimal getTax() {
        return extractAmount(getText(tax));
    }

    public BigDecimal getTotal() {
        return extractAmount(getText(total));
    }

    private BigDecimal extractAmount(String text) {

        String amount = text.substring(
                text.indexOf("$") + 1).trim();

        return new BigDecimal(amount);
    }

    public void clickFinish() {
        click(finishButton);
    }

    public void clickCancel() {
        click(cancelButton);
    }
}