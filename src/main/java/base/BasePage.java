package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import utils.PropertiesReader;
import utils.WaitUtils;

import java.util.List;

public class BasePage {

    protected final WebDriver driver;
    protected final WaitUtils waitUtils;

    public BasePage(WebDriver driver) {
        this.driver = driver;

        int timeout = Integer.parseInt(
                PropertiesReader.getProperty("explicit_wait"));

        this.waitUtils = new WaitUtils(driver, timeout);
    }

    public void openBaseUrl() {
        driver.get(PropertiesReader.getProperty("base_url"));
    }

    public void openPage(String url) {
        driver.get(url);
    }

    public void click(By locator) {
        waitUtils.waitForElementClickable(locator).click();
    }

    public void enterText(By locator, String text) {
        WebElement element =
                waitUtils.waitForElementVisible(locator);

        element.clear();
        element.sendKeys(text);
    }

    public String getText(By locator) {
        return waitUtils.waitForElementVisible(locator).getText();
    }

    public List<WebElement> getElements(By locator) {
        waitUtils.waitForElementPresent(locator);
        return driver.findElements(locator);
    }

    public boolean isElementDisplayed(By locator) {
        return waitUtils.waitForElementVisible(locator)
                .isDisplayed();
    }

    public boolean isElementInvisible(By locator) {
        return waitUtils.waitForElementInvisible(locator);
    }

    public void selectByVisibleText(By locator, String text) {
        WebElement element =
                waitUtils.waitForElementClickable(locator);

        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}