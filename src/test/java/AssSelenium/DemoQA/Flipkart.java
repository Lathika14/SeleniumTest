package AssSelenium.DemoQA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class Flipkart {
    WebDriver driver;

    @BeforeTest
    public void openChrome() {
        driver = new ChromeDriver();
        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();
    }

    @Test
    public void verifyTShirts() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Close login popup
        try {
            wait.until(ExpectedConditions
                    .elementToBeClickable(By.xpath("//button[text()='✕']"))).click();
        } catch (Exception e) {
            System.out.println("Login popup not displayed.");
        }

        // Hover on Fashion menu
        WebElement fashion = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.xpath("//span[text()='Fashion']")));
        Actions actions = new Actions(driver);
        actions.moveToElement(fashion).perform();

        // Click Men's T-Shirts
        WebElement tshirts = wait.until(ExpectedConditions
                .elementToBeClickable(By.xpath("//a[contains(text(),\"Men's T-Shirts\")]")));
        tshirts.click();

        // ✅ FIXED TITLE VERIFICATION
        wait.until(ExpectedConditions.titleContains("T shirt"));

        String title = driver.getTitle();
        System.out.println("Page Title: " + title);

        Assert.assertTrue(title.toLowerCase().contains("shirt"),
                "Title does not contain T-shirt related text");
    }

    @AfterTest
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(2000);
        driver.quit();
    }
}
