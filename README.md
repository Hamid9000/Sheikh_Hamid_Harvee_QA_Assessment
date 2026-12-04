# Harvee QA Automation Assessment
## 1. Project Setup

### Prerequisites

- Java: JDK 17
- Maven: 3.9.9
- Browser: Google Chrome
- IDE: IntelliJ IDEA (Optional)
- Git (for cloning the repository)
- Excel Viewer: Microsoft Excel or any compatible spreadsheet application (for viewing manual test cases)

### Maven Dependencies

- Selenium WebDriver: 4.40.0
- TestNG: 7.10.2
- Allure TestNG: 2.29.1

### Maven Plugins

- Maven Surefire Plugin: 3.5.2
- Allure Maven Plugin: 2.15.2

### Framework Design

- Design Pattern: Page Object Model (POM)
- Configuration Management: Properties File
- Data-Driven Testing: TestNG DataProvider
- Synchronization: Explicit Waits
- Failure Handling: Screenshot Listener
- Reporting: Allure and TestNG Reports

### Setup Instructions

1. Clone the Git repository:

   ```bash
   git clone https://github.com/Hamid9000/Sheikh_Hamid_Harvee_QA_Assessment.git
   ```

2. Navigate to the project directory:

   ```bash
   cd Sheikh_Hamid_Harvee_QA_Assessment
   ```

3. Open the project in IntelliJ IDEA (optional).
4. Set the Project SDK to Java 17.
5. Reload the Maven project to download the required dependencies.

## 2. Run Command

### Execute Automation Test Cases

To execute all automation test cases, open the terminal
from the project root directory and run the following command:

```bash
mvn clean test
```

### Generate Allure Report

To generate and save the Allure HTML Report, run:

```bash
mvn allure:report
```

### Open Allure Report

To generate and automatically open the Allure Report
in the default browser, run:

```bash
mvn allure:serve
```

**Note:** No separate Allure CLI installation is required.
The Allure Maven Plugin handles report generation and execution.

**Note:** No separate Allure CLI installation is required.
The Allure Maven Plugin handles report generation and execution.

### Reports and Screenshots

- [Allure Raw Results](target/allure-results/)
- [Failure Screenshots](screenshots/)

### Share Allure Report


Create a ZIP file using PowerShell:

```powershell
Compress-Archive -Path "target/site/allure-maven-plugin/*" -DestinationPath "Allure_Report.zip" -Force
```

- [Download Allure Report](Allure_Report.zip)

### Share TestNG Report

Create a ZIP file using PowerShell:

```powershell
Compress-Archive -Path "target/surefire-reports/*" -DestinationPath "TestNG_Report.zip" -Force
```

- [Download TestNG Report](TestNG_Report.zip)

**Note:** Both ZIP files will be generated in the project root
directory and can be shared with other users.
## 3. Manual to Automation Test Case Mapping

| Manual Case ID | Test Case Title                        | Automated Test Method                |
|----------------|----------------------------------------|--------------------------------------|
| TC01           | Login with valid credentials           | TC01_validLogin                      |
| TC02           | Login with locked-out user             | TC02_lockedUserLogin                 |
| TC03           | Login with invalid username            | Manual Only                          |
| TC04           | Login with invalid password            | Manual Only                          |
| TC05           | Login with empty username              | Manual Only                          |
| TC06           | Login with empty password              | Manual Only                          |
| TC07           | Sort price (Low to High)               | TC07_sortPriceLowToHigh              |
| TC08           | Sort price (High to Low)               | TC08_sortPriceHighToLow              |
| TC09           | Sort name (A to Z)                     | Manual Only                          |
| TC10           | Sort name (Z to A)                     | Manual Only                          |
| TC11           | Add a product to the cart              | Manual Only                          |
| TC12           | Verify cart badge and contents         | TC12_verifyCartOperations            |
| TC13           | Remove product from products page      | Manual Only                          |
| TC14           | Remove product from cart page          | Manual Only                          |
| TC15           | Checkout with missing first name       | TC15_TC16_TC17_verifyRequiredFields  |
| TC16           | Checkout with missing last name        | TC15_TC16_TC17_verifyRequiredFields  |
| TC17           | Checkout with missing postal code      | TC15_TC16_TC17_verifyRequiredFields  |
| TC18           | Checkout with minimum-length input     | Manual Only                          |
| TC19           | Verify checkout total and empty cart   | TC19_verifyCompleteCheckout          |
| TC20           | Cancel checkout without placing order  | Manual Only                          |
| TC21           | Verify logout functionality            | Manual Only                          |
| TC22           | Access products page after logout      | TC22_verifyUnauthorizedAccess        |
| TC23           | Verify application usability           | Manual Only                          |
| TC24           | Verify different screen sizes          | Manual Only                          |
| TC25           | Verify keyboard navigation and access  | Manual Only                          |

## 4. Scaling the Automation Suite to 200 Tests

To scale the automation suite to 200 test cases,
I would organize test cases module-wise and use the
Page Object Model to maintain locators and reusable methods.
I would use TestNG groups to categorize test cases into
smoke, sanity and regression suites.
To reduce execution time, I would implement parallel
execution using ThreadLocal WebDriver.
I would maintain test data and environment configurations separately.
I would also integrate the automation suite with Jenkins
for CI/CD execution and use reporting tools and failure
screenshots to analyze test failures.
This approach would make the framework reusable,
scalable and easy to maintain.