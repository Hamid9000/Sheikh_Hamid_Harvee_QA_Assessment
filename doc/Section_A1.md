# Section A1 - Manual Test Suite

## 1. Questions and Assumptions

Since clarification from the Product Owner is not available,
the following assumptions will be used for testing.

### Question 1

**Question:**
What is the expected minimum and maximum length of the postal code?
Should it accept numeric or alphanumeric values?

**Assumption:**
No specific length or format validation is assumed because postal
code formats vary from country to country. A fixed 6-digit length
cannot be assumed without knowing the supported countries.

### Question 2

**Question:**
Should the first name and last name accept numbers and special characters?

**Assumption:**
Names should accept alphabets, spaces, hyphens and apostrophes,
but not numbers.

### Question 3

**Question:**
Is the tax rate fixed or variable? If it is fixed, what percentage
should be applied to the item total? Is it 8%?

**Assumption:**
A fixed tax rate of 8% is assumed for testing purposes.
The tax amount should be rounded to two decimal places.

### Question 4

**Question:**
Should the cart items be retained after logout and login again?

**Assumption:**
Cart items should be retained when the same user logs in again.

### Question 5

**Question:**
What should happen when a logged-out user directly accesses
an inner page URL?

**Assumption:**
The user should be redirected to the login page and should not
be allowed to access the requested page.

### Question 6

**Question:**
Which browsers and screen sizes should be supported?

**Assumption:**
Testing will cover Google Chrome on desktop and mobile screen sizes.

### Question 7

**Question:**
Should the password field mask the entered characters?

**Assumption:**
The password field should mask the entered characters by default
to prevent the password from being visible to others.

## 2. Manual Test Cases

Detailed manual test cases are available in the following Excel file:

[Manual Test Cases](Manual_Test_Cases.xlsx)

## 3. Exploratory Charter

**Charter ID:** EC01

**Title:** Explore shopping and checkout functionality
using problem_user.

**Application:** SauceDemo

**Application URL:** https://www.saucedemo.com/

**Test User:** problem_user

**Password:** secret_sauce

**Time Box:** 15 minutes

**Objective:**
To identify functional and usability issues and unexpected
behaviour during the shopping and checkout process.

**Pre-condition:**
The application is accessible and the user is on the Login page.

**Scope:**
Login, product browsing, sorting, cart operations,
navigation, checkout and order placement.

### Exploratory Testing Activities

| Duration  | Area          | Testing Activity                                        |
|-----------|---------------|---------------------------------------------------------|
| 0–2 min   | Login         | Verify login and Products page.                         |
| 2–5 min   | Products      | Explore product details, images and sorting options.    |
| 5–8 min   | Cart          | Explore add/remove operations, badge and cart contents. |
| 8–13 min  | Checkout      | Explore mandatory fields, validation and order total.   |
| 13–15 min | Documentation | Record identified issues and observations.              |
**Expected Outcome:**
Identify unexpected behaviour and potential defects specific
to problem_user and document the steps to reproduce them.

**Assumption:**
The problem_user account is selected for exploratory testing
because it represents a user with known problems.

### Observations and Findings

| ID   | Area       | Observation                                  | Impact                                   |
|------|------------|----------------------------------------------|------------------------------------------|
| EF01 | Sorting    | Name (A to Z) sorting did not work.          | Incorrect alphabetical order.            |
| EF02 | Sorting    | Name (Z to A) sorting did not work.          | Incorrect alphabetical order.            |
| EF03 | Sorting    | Price (low to high) sorting did not work.    | Incorrect price order.                   |
| EF04 | Sorting    | Price (high to low) sorting did not work.    | Incorrect price order.                   |
| EF05 | Navigation | About page did not load correctly.           | About information unavailable.           |
| EF06 | Checkout   | Last name field did not work correctly.      | Checkout may be blocked.                 |

### Exploratory Testing Summary

During exploratory testing using problem_user, six issues
were identified related to product sorting, navigation
and checkout functionality.

- Product Sorting: 4 observations
- Navigation: 1 observation
- Checkout: 1 observation

The biggest risk identified during exploratory testing
is the last name field issue, as it may prevent users
from completing the checkout process and placing an order.

I would recommend investigating the checkout issue first,
followed by the product sorting issues.

**Additional Observation:**
The About page issue was identified during exploratory
testing, although it is not explicitly included in
the given business rules.

**Limitation:**
The root cause of the identified issues has not been confirmed.
Further investigation is required.


## 4. Test Strategy

**UI Automation:**
I would automate critical and repetitive business scenarios,
including valid login, locked-out user login, price sorting,
cart operations, mandatory checkout field validation,
complete checkout and unauthorized page access.

**API and Unit Testing:**
If API or unit testing is available, I would validate
authentication, sorting logic, cart operations, input
validation, tax calculations and order creation at these
layers to reduce UI dependency and execution time.

**Manual Testing:**
I would keep usability, accessibility, screen-size
compatibility and exploratory testing manual for this
assessment.

**Biggest Remaining Risk:**
Biggest Remaining Risk: Even if all manual and UI automation test cases pass, backend order processing remains unverified. Additionally, the tax rate of 8% is based on an assumption and has not been confirmed by the Product Owner. I would report these risks to the client and recommend backend validation, if available, and confirmation of the tax requirements before release.

Hi,

During today's testing, we identified two issues:

- Price sorting is not working correctly.
- Checkout fails approximately once in every 10 test runs but works when retried.

My main concern is checkout, as it may lead to lost orders and revenue.

I recommend investigating the checkout issue today and making the final release decision tomorrow morning based on the test results.

Alternatively, we can deploy the new version on Friday for internal users only, while customers continue using the stable version, if feasible.

Once checkout stability is confirmed and the sorting issue is fixed or safely disabled, we can gradually release the new version while monitoring order failures.

I will share the updated testing status tomorrow morning.

Thanks,
Sheikh Hamid