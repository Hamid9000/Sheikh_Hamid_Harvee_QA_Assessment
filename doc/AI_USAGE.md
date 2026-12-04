# AI Usage Documentation

## Use 1 – Understanding the Assessment Document

**Task:** To understand the assessment document and its requirements.

**AI Tool:** ChatGPT

**Prompt:** Please explain this document.

**Follow-up Question:** What are the main sections and
subsections in this document?

**Verification:** I compared the AI explanation with the
original assessment document to check whether the
requirements were correctly understood.

**Changes:** I asked follow-up questions wherever I had
doubts and clarified the difference between mandatory
requirements and additional suggestions.

---

## Use 2 – Generating Product Owner Questions

**Task:** To generate questions to ask the Product Owner.

**AI Tool:** ChatGPT

**Prompt:** Act as a QA Tester. What questions can I ask
the Product Owner about this use case?

**Verification:** I reviewed each suggested question to
check whether it was relevant to the business rules
and unclear requirements.

**Changes:** I selected only relevant questions and
modified them according to my understanding of the
application and business requirements.

---

## Use 3 – Refining the Tax Calculation Question

**Task:** To improve the Product Owner question related
to tax calculation.

**AI Tool:** ChatGPT

**Prompt:** Suggest a question to ask the Product Owner
about tax calculation.

**Verification:** I reviewed the following AI-generated
question:

"What tax rate should be applied to the item total,
and what rounding rules should be followed?"

I found that the question did not specifically ask
whether the tax rate was fixed or variable.

**Changes:** I modified the question to make it more
specific and included the observed tax percentage
for clarification.

**Modified Question:**

Is the tax rate fixed or variable? If it is fixed,
what percentage should be applied to the item total?
Is it 8%?

---

## Use 4 – Grammar and Spelling Correction

**Task:** To correct grammar, spelling and sentence
structure in the assessment documentation.

**AI Tool:** ChatGPT

**Prompt:** Correct the grammar and spelling mistakes
without changing the original meaning.

**Verification:** I reviewed the corrected sentences
to check whether the original meaning and technical
information were preserved.

**Changes:** I selected suitable corrections and kept
the language simple and professional according to
my understanding.

---

## Use 5 – Manual Test Case Generation

**Task:** To generate manual test cases based on the
given use case and business rules.

**AI Tool:** ChatGPT

**Prompt:**

Give me test cases for the following feature.

Use Case – Shop and Check Out

"As a registered customer, I want to log in, browse
and sort products, add them to my cart and check out,
so that I can place an order."

Application: Sauce Demo, a public practice store.
Its login page lists the test users, including a
locked-out user and users with known problems,
and the shared password.

Business Rules:

1. Only valid, unlocked users can log in.
2. Products can be sorted by name (A to Z, Z to A)
   and by price (low to high, high to low).
3. The cart badge shows how many items are in the cart.
   Items can be removed from the products page or
   from the cart.
4. Checkout needs a first name, a last name and
   a postal code.
5. The overview page shows the item total, the tax
   and the total. Finish places the order and empties
   the cart. Cancel goes back without placing the order.
6. A logged-out user cannot open inner pages by
   typing their URL.

**Verification:** I reviewed the generated test cases
against the given business rules and assessment
requirements. I checked the positive, negative,
boundary, usability, accessibility, compatibility
and security scenarios.

I also executed manual test cases on the SauceDemo
application to verify the expected behaviour.

**Changes:** I modified test case titles, steps,
pre-conditions, test data, expected results and
priorities wherever required. I selected 25 test
cases based on the assessment requirements.

---

## Use 6 – Test Case Selection for Automation

**Task:** To identify suitable manual test cases
for UI automation and provide a reason for each
selection.

**AI Tool:** ChatGPT

**Prompt:** Provide a reason for selecting or not
selecting each manual test case for automation.

**Verification:** I reviewed each suggested reason
based on business criticality, regression frequency,
manual execution effort and assessment requirements.

Initially, AI suggested keeping the invalid username,
invalid password, empty username and empty password
test cases manual.

I identified that these scenarios are also important
for regular regression testing because login is a
critical business functionality.

**Changes:** I changed the automation selection from
No to Yes for TC03, TC04, TC05 and TC06.

I also modified the automation selection reasons
wherever required.

As a result, the number of test cases selected for
automation increased from 10 to 14.

## Use 7 – Page Object Class Generation

**Task:** To generate Page Object Classes for the
SauceDemo application based on the manual test cases.

**AI Tool:** ChatGPT

**Prompt (Reconstructed):** Act as a QA Automation Engineer.
Generate all the required Page Object Classes for the
SauceDemo application using Java, Selenium WebDriver
and the Page Object Model design pattern.

Follow the requirements below:

- Use my existing BasePage, WaitUtils and PropertiesReader classes.
- Use constructor injection to initialize WebDriver.
- Keep locators and page-specific methods inside their respective page classes.
- Use explicit waits instead of fixed waits.
- Use dynamic locators for adding and removing products.
- Provide methods to retrieve all product names and prices for sorting validation.
- Provide methods to verify cart contents and cart badge count.
- Provide methods for checkout field validation, item total, tax, final total and order confirmation.
- Keep assertions outside the page classes.
- Keep the code simple, reusable and easy to maintain.
- Cover the functionality required by my manual test cases.

**Verification:** I reviewed the AI-generated page classes
against the application elements, manual test cases
and assessment requirements.

I am verifying the locators, reusable methods, page
navigation, sorting logic, cart operations and checkout
functionality during test execution.

**Changes:** Initially, AI generated login methods with
a void return type. Because of this, I had to create
the ProductsPage object separately in the test classes.

During code review, I identified this improvement
and asked AI to modify the login methods to return
the respective Page Objects.

I separated the positive and negative login operations
into two methods:

- loginSuccessfully() – Returns ProductsPage.
- loginExpectingFailure() – Returns LoginPage.

I made these changes to improve page navigation,
code readability and maintainability.

**Verification Status:** Test execution and debugging
are in progress.

**Verification Status:** Pending test execution.
## Use 8 – Automation Test Class Generation

**Task:** To generate automation test classes for the
SauceDemo application based on the selected manual
test cases and existing Page Object Classes.

**AI Tool:** ChatGPT

**Prompt (Reconstructed):** Act as a QA Automation Engineer.
Generate all the required automation test classes using
Java, Selenium WebDriver and TestNG.

Follow the requirements below:

- Use my existing BaseTest, DriverManager, PropertiesReader
  and Page Object Classes.
- Follow my existing automation coding style.
- Automate only the selected manual test cases.
- Start each test method name with its manual test case ID.
- Keep all assertions inside the test classes.
- Use TestNG DataProvider for mandatory checkout field validation.
- Verify the complete product price list for sorting.
- Verify cart badge count and cart contents.
- Verify item total, tax, final total and order confirmation.
- Verify that the cart is empty after order placement.
- Verify unauthorized access to the Products page after logout.
- Ensure that every test case runs independently.
- Do not use fixed waits or test method dependencies.
- Keep the code simple, readable and easy to maintain.

**Verification:** I reviewed the generated test classes
against the selected manual test cases and assessment
requirements.

I started executing the generated test cases and
identified a locator-related failure during cart operations.
I am reviewing the locators, assertions, test data and
expected results against the actual application behavior.

**Changes:** I selected the following four test classes
based on their respective functionality:

- LoginTest
- ProductsTest
- CartTest
- CheckoutTest

I limited the automation scope to 10 selected manual
test cases instead of automating all 25 test cases.

I moved the unauthorized access test case (TC22) into
LoginTest instead of maintaining a separate SecurityTest class.

I also removed the manual test case IDs from the
DataProvider and retained only the test data and
expected error messages.

During code review, I identified that the AI-generated
login methods used void return types, and the Page Objects
were created separately inside the test methods.

I asked AI to modify the login methods to return the
respective Page Objects based on the expected navigation.

I separated positive and negative login operations
using the following methods:

- loginSuccessfully() – Returns ProductsPage.
- loginExpectingFailure() – Returns LoginPage.

I updated the LoginTest class accordingly and removed
the separate initialization of ProductsPage.

These changes improve code readability, maintainability
and Page Object navigation while keeping the validation
and assertions inside the test classes.

**Verification Status:** Test execution and debugging
are in progress. The modified login methods and test
cases require re-execution to verify their behavior.