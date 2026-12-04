## B1 – Review AI-Generated Code

### 1. Code Conversion

The given AI-generated code is written using Playwright
and JavaScript. Since I am more familiar with Java,
Selenium WebDriver and TestNG, I used AI to convert
the given code into Java for easier code review.

I asked AI to retain the original test flow, logic,
locators, hardcoded values, fixed wait and assertion
logic without fixing or improving the code.

### 2. Converted Code (Before Review)
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTotalTest {

    @Test(description = "cart total is correct")
    public void verifyCartTotal() throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com");

        driver.findElement(By.cssSelector("#user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.cssSelector("#password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.cssSelector("#login-button"))
                .click();

        driver.findElement(By.xpath("//button[text()='Add to cart']"))
                .click();

        Thread.sleep(3000);

        driver.findElement(By.cssSelector(".shopping_cart_link"))
                .click();

        driver.findElement(By.cssSelector("#checkout"))
                .click();

        driver.findElement(By.cssSelector("#first-name"))
                .sendKeys("A");

        driver.findElement(By.cssSelector("#last-name"))
                .sendKeys("B");

        driver.findElement(By.cssSelector("#postal-code"))
                .sendKeys("1");

        driver.findElement(By.cssSelector("#continue"))
                .click();

        String total = driver.findElement(
                By.cssSelector(".summary_total_label"))
                .getText();

        Assert.assertTrue(total != null && !total.isEmpty());
    }
}

### 3. Problems Identified
B1 – Review AI-Generated Code
Problems Identified
1. Hardcoded Base URL

The application URL is hardcoded in the test. It should be maintained in a configuration file so that we can easily change the test environment without modifying the test code.

2. Hardcoded Credentials

The username and password are hardcoded in the test. They should be maintained in a configuration file or environment variables.

3. Generic Product Locator

The Add to cart locator is not specific to any product. Since multiple products have the same button text, the test may select an unintended product. A product-specific locator should be used.

4. Fixed Wait

The code uses a fixed wait of 3 seconds. This increases execution time unnecessarily and may cause test failures if the application takes longer to respond. Condition-based waits should be used instead.

5. Missing Login Validation

The test does not verify whether the user has successfully logged in before performing cart operations.

6. Missing Cart Validation

The test does not verify whether the expected product has been successfully added to the cart.

7. Product Price Is Not Captured

The test does not capture the selected product price before adding it to the cart. Without this value, the expected item total cannot be calculated independently.

8. Missing Item Total Validation

The test does not compare the selected product price with the item total displayed on the checkout overview page.

9. Missing Tax Validation

The test does not verify whether the tax amount is calculated correctly according to the applicable tax rate.

10. Missing Final Total Calculation

The test does not calculate the expected final total by adding the item total and tax.

11. Incorrect Assertion

The assertion expect(total).toBeTruthy() only checks whether the total contains a non-empty value. It does not verify whether the displayed amount is correct.

12. Possibility of False Positive

Even if the application displays an incorrect total, the test may still pass because the assertion does not compare the actual total with the expected total.

13. Locators Inside the Test

All locators are directly written inside the test. I would move them into their respective Page Object Classes to improve reusability and maintainability.

14. Hardcoded Checkout Test Data

The checkout information is directly written inside the test. I would maintain it separately if the same test data is required across multiple test cases.

15. Missing Checkout Navigation Validation

The test does not explicitly verify whether the checkout overview page is displayed before retrieving the total.
Review Conclusion
Based on my review, I would not approve this code for merging because it does not validate the actual cart total, which is the main objective of this test.

I would first fix the assertion logic, validate the selected product price, item total, tax and final total, and then execute the corrected test before approving it for merging.

### 4. Corrected Test Code

public class CartTotalTest extends BaseTest {

    @Test(
            description = "Verify cart total calculation",
            priority = 1
    )
    public void verifyCartTotal() {

        String username =
                PropertiesReader.getProperty("standard_user");

        String password =
                PropertiesReader.getProperty("password");

        String productName = "Sauce Labs Backpack";

        String firstName = "rahul";
        String lastName = "kumar";
        String postalCode = "411014";

        BigDecimal taxRate = new BigDecimal("0.08");

        // Login with valid credentials

        LoginPage loginPage =
                new LoginPage(DriverManager.getDriver());

        loginPage.openLoginPage();

        ProductsPage productsPage =
                loginPage.loginSuccessfully(username, password);

        Assert.assertTrue(
                productsPage.isProductsPageDisplayed(),
                "Products page is not displayed"
        );

        // Capture selected product price

        BigDecimal expectedItemTotal =
                productsPage.getProductPrice(productName);

        // Add selected product to cart

        productsPage.addProductToCart(productName);

        Assert.assertEquals(
                productsPage.getCartBadgeCount(),
                1,
                "Cart badge count mismatch"
        );

        // Open cart page

        productsPage.openCart();

        CartPage cartPage =
                new CartPage(DriverManager.getDriver());

        Assert.assertTrue(
                cartPage.isCartPageDisplayed(),
                "Cart page is not displayed"
        );

        Assert.assertTrue(
                cartPage.isProductPresentInCart(productName),
                "Selected product is not present in the cart"
        );

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                1,
                "Cart item count mismatch"
        );

        // Proceed to checkout

        cartPage.clickCheckout();

        CheckoutInformationPage checkoutInformationPage =
                new CheckoutInformationPage(DriverManager.getDriver());

        checkoutInformationPage.enterCheckoutInformation(
                firstName, lastName, postalCode);

        checkoutInformationPage.clickContinue();

        // Verify checkout overview page

        CheckoutOverviewPage checkoutOverviewPage =
                new CheckoutOverviewPage(DriverManager.getDriver());

        Assert.assertTrue(
                checkoutOverviewPage.isCheckoutOverviewPageDisplayed(),
                "Checkout overview page is not displayed"
        );

        // Verify item total

        BigDecimal actualItemTotal =
                checkoutOverviewPage.getItemTotal();

        Assert.assertEquals(
                actualItemTotal.compareTo(expectedItemTotal),
                0,
                "Item total mismatch"
        );

        // Calculate and verify tax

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

        // Calculate expected final total

        BigDecimal expectedTotal =
                expectedItemTotal.add(expectedTax);

        BigDecimal actualTotal =
                checkoutOverviewPage.getTotal();

        // Verify final total

        Assert.assertEquals(
                actualTotal.compareTo(expectedTotal),
                0,
                "Final total mismatch"
        );
    }
}
## B2. Test an AI Feature

### Selected Scenario: Test Case Generator

An internal tool turns a user story into test cases in a fixed JSON format, which is imported straight into the test management tool.

As a QA Engineer, I would prepare an evaluation set containing different user stories with predefined requirements and expected test scenarios. I would perform the following four checks to evaluate the quality and accuracy of the AI-generated test cases.

### 1. Requirement Coverage

**What to check:**

I would verify whether the AI-generated test cases cover all the business requirements and acceptance criteria mentioned in the user story, including applicable positive, negative and boundary scenarios.

**Scoring Method:** By Rubric.

**Scoring Criteria:**

I would prepare a checklist of expected test scenarios based on the business requirements and acceptance criteria. I would compare the generated test cases against this checklist.

**Scoring Formula:**

Score (%) = (Covered Expected Scenarios / Total Expected Scenarios) × 100

**Example:**

- Total Expected Scenarios = 20
- Covered Expected Scenarios = 18

**Calculation:** (18 / 20) × 100 = 90%

**Why:**

A predefined rubric helps evaluate requirement coverage in a consistent and measurable way.

### 2. Invented Requirements (Hallucination)

**What to check:**

I would verify whether the AI has generated any test cases based on unsupported requirements or business rules.

**Scoring Method:** Human Review.

**Scoring Criteria:**

I would review each generated test case against the original user story and acceptance criteria and identify test cases containing invented requirements.

**Scoring Formula:**

Score (%) = (Test Cases Without Invented Requirements / Total Generated Test Cases) × 100

**Example:**

- Total Generated Test Cases = 100
- Test Cases with Invented Requirements = 2
- Test Cases Without Invented Requirements = 98

**Calculation:** (98 / 100) × 100 = 98%

**Why:**

Human review helps identify unsupported requirements by understanding the business context and acceptance criteria.

### 3. Duplicate Test Cases

**What to check:**

I would verify whether the AI has generated duplicate test cases that cover the same test objective, test conditions and expected results, even if the wording is different.

**Scoring Method:** Human Review.

**Scoring Criteria:**

I would compare the generated test cases and identify unnecessary duplicate test cases, counting each additional duplicate separately.

**Scoring Formula:**

Score (%) = (Unique Test Cases / Total Generated Test Cases) × 100

**Example:**

- Total Generated Test Cases = 100
- Additional Duplicate Test Cases = 5
- Unique Test Cases = 95

**Calculation:** (95 / 100) × 100 = 95%

**Why:**

Human review helps identify duplicate test cases based on their actual purpose, even when the wording is different.

### 4. JSON Format Validation

**What to check:**

I would verify whether the AI-generated output follows the predefined JSON schema, including JSON syntax, mandatory fields, field names and data types.

I would also verify whether the generated output can be successfully imported into the test management tool.

**Scoring Method:** Automatically.

**Scoring Criteria:**

I would use a JSON Schema Validator to validate each generated JSON output and perform an automated import check.

**Scoring Formula:**

Score (%) = (Valid and Successfully Imported JSON Outputs / Total Generated JSON Outputs) × 100

**Example:**

- Total Generated JSON Outputs = 20
- Valid and Successfully Imported JSON Outputs = 19

**Calculation:** (19 / 20) × 100 = 95%

**Why:**

JSON format validation is rule-based and can be performed automatically without human judgment.



## **B3. Defect Report**

**Summary:** [Products Module] Products are not displayed in ascending order of price when the user selects the "Price (low to high)" sorting option.

**Issue Type:** Bug

**Severity:** Medium

**Priority:** High

**Affects Version/s:** 4.2.0

**Environment:**

- Application: Sauce Demo
- Browser: Google Chrome (v158.0.0.0)
- Operating System: Windows 11

**Reproducibility:** 100% (Every run)

### **Description**

When the user selects the "Price (low to high)" sorting option on the Products page, the products are not displayed in ascending order of price. A product priced at $29.99 appears before a product priced at $15.99. This issue is consistently reproducible since release 4.2.0.

### **Preconditions**

The user should have valid and unlocked login credentials.

### **Steps to Reproduce**

1. Launch the Sauce Demo application in Google Chrome.
2. Log in with valid credentials.
3. Navigate to the Products page.
4. Click on the product sorting dropdown.
5. Select the "Price (low to high)" option.
6. Verify the order of the displayed product prices.

### **Expected Result**

All products should be displayed in ascending order of price. The product priced at $15.99 should appear before the product priced at $29.99.

### **Actual Result**

The product priced at $29.99 appears before the product priced at $15.99 after selecting the "Price (low to high)" sorting option.

### **Severity Reason**

I would assign Medium severity because the defect affects the product sorting functionality and customer experience, but it does not appear to block critical business functionalities such as adding products to the cart, completing checkout or placing an order.

### **Attachments**

I would attach the following evidence to the defect:

- Screenshot showing the selected sorting option and incorrect product price order.
- Screen recording showing the steps to reproduce the defect.
- Browser console logs, if any relevant errors are observed.

