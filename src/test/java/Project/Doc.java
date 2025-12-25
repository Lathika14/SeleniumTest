/*# Test Automation Report

## Project Name

SauceDemo E‑Commerce Checkout Automation

## Test Framework

* **Language:** Java
* **Automation Tool:** Selenium WebDriver
* **Test Framework:** TestNG
* **Browser:** Google Chrome
* **Design Pattern:** Basic TestNG structure with `@BeforeMethod` and `@AfterMethod`

        ---

        ## Test Class Name

`CheckOut`

        ## Test Objective

To verify that a user can successfully:

1. Log in to the SauceDemo application
2. Add a product to the cart
3. Navigate to the cart
4. Complete the checkout process
5. Confirm order success message

---

        ## Test Environment

* **Application URL:** [https://www.saucedemo.com/v1/](https://www.saucedemo.com/v1/)
        * **Operating System:** Windows
* **Browser Version:** Latest Chrome
* **Java Version:** JDK 17

        ---

        ## Test Data

        | Field       | Value         |
        | ----------- | ------------- |
        | Username    | standard_user |
        | Password    | secret_sauce  |
        | First Name  | Lathika       |
        | Last Name   | S             |
        | Postal Code | 3845237       |

        ---

        ## Test Scenario

**Scenario Name:** Successful Checkout Flow

**Description:**
Verify that a valid user can place an order and receive a confirmation message.

        ---

        ## Test Steps and Expected Results

        | Step No | Action                                   | Expected Result                      |
        | ------- | ---------------------------------------- | ------------------------------------ |
        | 1       | Launch browser and open SauceDemo URL    | Application loads successfully       |
        | 2       | Enter valid username                     | Username accepted                    |
        | 3       | Enter valid password                     | Password accepted                    |
        | 4       | Click Login button                       | User navigates to products page      |
        | 5       | Click Add to Cart                        | Product added to cart                |
        | 6       | Click Cart icon                          | Cart page opens                      |
        | 7       | Click Checkout button                    | Checkout information page opens      |
        | 8       | Enter first name, last name, postal code | Details accepted                     |
        | 9       | Click Continue                           | Overview page displayed              |
        | 10      | Click Finish                             | Order completed                      |
        | 11      | Verify success message                   | “THANK YOU FOR YOUR ORDER” displayed |

        ---

        ## Assertion Used

```java
Assert.assertEquals(equal.getText(), "THANK YOU FOR YOUR ORDER");
        ```

This assertion validates that the order was placed successfully.

---

        ## Test Result

* **Status:** ✅ PASSED
* **Remarks:** Checkout flow completed successfully without errors.

        ---

        ## Pre‑Conditions

* ChromeDriver is installed and configured
* Internet connection is available
* Valid login credentials are used

---

        ## Post‑Conditions

* Browser is closed after execution
* User session is terminated

---

        ## TestNG Annotations Used

* `@BeforeMethod` → Browser setup and URL launch
* `@Test` → Executes checkout test case
        * `@AfterMethod` → Browser cleanup

---

        ## Conclusion

The automated test successfully validates the complete checkout functionality of the SauceDemo application. The system behaves as expected, and the confirmation message confirms a successful order placement.

---

        **Prepared By:** Lathika
**Automation Type:** Functional UI Testing
*/