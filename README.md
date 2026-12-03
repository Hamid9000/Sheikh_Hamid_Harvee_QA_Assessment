README.md का Final Structure
No.	Heading	Requirement
1	Project Overview	Optional
2	Technology Stack	Optional
3	Project Structure	Optional
4	Project Setup	Mandatory
5	Test Execution Command	Mandatory
6	Test Case Mapping	Mandatory
7	Reports and Screenshots Location	Recommended
8	Scaling the Suite to 200 Tests	Mandatory




Company की instruction के अनुसार `README.md` में 4 mandatory sections होने चाहिए। इन 4 sections के अंदर आपको क्या-क्या लिखना चाहिए, वह नीचे बताया है।

## **1. Project Setup**

- Required Java version.
- Required Maven version.
- Required browser.
- Git repository clone करने की command.
- Project setup instructions.
- Base URL configuration.
- Test user configuration.
- Required dependencies install करने की command, यदि आवश्यक हो।

## **2. Run Command**

- सभी automation test cases execute करने की command.
- Command किस directory से execute करनी है।

**Example:**

`mvn clean test`

## **3. Manual to Automation Test Case Mapping**

- सभी Manual Test Case IDs.
- Manual Test Case Title.
- Corresponding Automated Test Method Name.
- जो test case automate नहीं किया है, उसके सामने `Manual Only` लिखना है।

**Example:**

| Manual Case ID | Test Case Title   | Automated Test       |
| -------------- | ----------------- | -------------------- |
| TC01           | Valid Login       | TC01_validLogin      |
| TC02           | Locked User Login | TC02_lockedUserLogin |
| TC03           | Invalid Login     | Manual Only          |
| TC04           | Price Sorting     | TC04_priceSorting    |

ध्यान रखें कि आपके सभी 20–25 manual test cases इस mapping table में होने चाहिए।

## **4. Scaling the Automation Suite to 200 Tests**

इसमें एक paragraph लिखना है। उस paragraph में आप निम्नलिखित points cover कर सकते हैं:

- Module-wise test case organization.
- Page Object Model.
- Reusable methods.
- Centralized locator management.
- TestNG Groups.
- Parallel execution.
- ThreadLocal WebDriver.
- Test data management.
- Environment configuration management.
- CI/CD integration.
- Reporting and failure analysis.
- Framework maintainability.

**महत्वपूर्ण:** Company ने सिर्फ इन 4 main sections को mandatory बताया है।&#x20;

Candidate Assessment.pdf

&#x20;इनके अंदर कौन-कौन से sub-points लिखने हैं, इसकी अलग से list नहीं दी है। ऊपर के sub-points मैंने उन mandatory requirements को practically पूरा करने के लिए सुझाए हैं।

Project Setup

Required Java version.
- Required Maven version.
- Required browser.
- Git repository clone करने की command.
- Project setup instructions.
- Base URL configuration.
- Test user configuration.
- Required dependencies install करने की command, यदि आवश्यक हो।




1. Project Setup
   Prerequisites
- Java: JDK 17
- Maven: 3.9.9
- Browser: Google Chrome
- IDE: IntelliJ IDEA
- Git
 
   Setup Instructions
  Clone the Git repository using the following command:

git clone <repository-url>

2. Open the project in IntelliJ IDEA.

3. Set the Project SDK to Java 17.

4. Reload the Maven project to download all required dependencies.

5. Navigate to the src/test/resources/config.properties file.

6. Configure the base URL and test user credentials.

7. Make sure Google Chrome is installed on your system.