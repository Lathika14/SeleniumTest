package AssSelenium.DemoQA;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.List;

public class IndigoFlightBooking {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeTest
    public void setup() {

        ChromeOptions options = new ChromeOptions();

        // 🔥 CRITICAL OPTIONS (ANTI-BOT BYPASS)
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        driver.get("https://www.goindigo.in/");

        // 🔥 REMOVE SELENIUM DETECTION
        ((JavascriptExecutor) driver).executeScript(
                "Object.defineProperty(navigator, 'webdriver', {get: () => undefined})"
        );

        // 🔥 FORCE UI TO LOAD (SIMULATE HUMAN ACTION)
        Actions actions = new Actions(driver);
        actions.moveByOffset(10, 10).click().perform();
    }

    @Test
    public void bookFlight() {

        /* ---------------- HANDLE COOKIES ---------------- */
        try {
            WebElement acceptCookies = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[contains(text(),'Accept')]")));
            acceptCookies.click();
        } catch (Exception e) {
            System.out.println("No cookie popup");
        }

        /* -------- ONE WAY IS DEFAULT – NO CLICK NEEDED -------- */

        /* ---------------- FROM CITY ---------------- */
        WebElement fromCity = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[text()='From']/following-sibling::input")));

        fromCity.click();
        fromCity.sendKeys("Chennai");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(text(),'Chennai')]"))).click();

        /* ---------------- TO CITY ---------------- */
        WebElement toCity = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@aria-label='To']")));

        toCity.click();
        toCity.sendKeys("Pune");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(text(),'Pune')]"))).click();

        /* ---------------- DATE SELECTION ---------------- */
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(@class,'calendar')]"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//td[contains(@class,'today')]"))).click();

        /* ---------------- SEARCH FLIGHTS ---------------- */
        WebElement searchBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Search')]")));

        searchBtn.click();

        /* ---------------- VERIFY RESULTS PAGE ---------------- */
        WebElement resultsHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Flights')]")));

        Assert.assertNotNull(resultsHeader);
        Assert.assertTrue(resultsHeader.isDisplayed(),
                "Flight results page not displayed");
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}
