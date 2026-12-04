package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutInformationPage extends BasePage {

    public CheckoutInformationPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    private final By pageTitle =
            By.cssSelector(".title");

    private final By firstNameInput =
            By.id("first-name");

    private final By lastNameInput =
            By.id("last-name");

    private final By postalCodeInput =
            By.id("postal-code");

    private final By continueButton =
            By.id("continue");

    private final By cancelButton =
            By.id("cancel");

    private final By errorMessage =
            By.cssSelector("[data-test='error']");

    // Page Methods
    public String getPageTitle() {
        return getText(pageTitle);
    }

    public boolean isCheckoutInformationPageDisplayed() {
        return isElementDisplayed(firstNameInput);
    }

    public void enterFirstName(String firstName) {
        enterText(firstNameInput, firstName);
    }

    public void enterLastName(String lastName) {
        enterText(lastNameInput, lastName);
    }

    public void enterPostalCode(String postalCode) {
        enterText(postalCodeInput, postalCode);
    }

    public void enterCheckoutInformation(
            String firstName,
            String lastName,
            String postalCode) {

        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }

    public void clickContinue() {
        click(continueButton);
    }

    public void clickCancel() {
        click(cancelButton);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}