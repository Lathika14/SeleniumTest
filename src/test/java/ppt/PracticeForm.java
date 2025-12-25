package ppt;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.awt.*;
import java.time.Duration;

public class PracticeForm {
    WebDriver driver;
    @BeforeTest
    public void openchrome() {
        driver = new ChromeDriver();
        driver.get("https://demoqa.com/automation-practice-form");
        driver.manage().window().maximize();
    }
    @Test
    public void test() throws InterruptedException, AWTException {
        WebElement firstname= driver.findElement(By.id("firstName"));
        firstname.sendKeys("lathika");
        WebElement lsstname= driver.findElement(By.id("lastName"));
        lsstname.sendKeys("s");
        WebElement email= driver.findElement(By.xpath("//input[@id='userEmail']"));
        email.sendKeys("slathika@gmail.com");
        JavascriptExecutor j=(JavascriptExecutor) driver;
        j.executeScript("window.scrollBy(0,450);");//label[@class='custom-control-label' and text()='Female']

        WebElement gender= driver.findElement(By.xpath("//label[@class='custom-control-label' and text()='Female']"));
        gender.click();

        WebElement num= driver.findElement(By.xpath("//input[@id='userNumber']"));
        num.sendKeys("4511111111111");

        WebElement dateInput = driver.findElement(By.id("dateOfBirthInput"));
        dateInput.click();

// Select Year
        WebElement yearDropdown = driver.findElement(By.className("react-datepicker__year-select"));
        yearDropdown.click();
        yearDropdown.sendKeys("2004");

// Select Month
        WebElement monthDropdown = driver.findElement(By.className("react-datepicker__month-select"));
        monthDropdown.click();
        monthDropdown.sendKeys("February");
        // WAIT for calendar to re-render (IMPORTANT)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

// Wait until day 14 of CURRENT month is clickable
        WebElement day14 = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[contains(@class,'react-datepicker__day--014') and " +
                                "not(contains(@class,'react-datepicker__day--outside-month'))]")
                )
        );

// Click using JavaScript (AVOIDS wrong offset click)
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", day14);

        WebElement subjectInput = driver.findElement(
                By.xpath("//input[@id='subjectsInput']")
        );

        subjectInput.sendKeys("English");
        subjectInput.sendKeys(Keys.ENTER);

        WebElement hobbyMusic = driver.findElement(
                By.xpath("//label[@for='hobbies-checkbox-3']")
        );
        hobbyMusic.click();

        WebElement upload = driver.findElement(By.id("uploadPicture"));
        upload.sendKeys("C:\\Users\\rajub\\Downloads\\sampleFile.jpeg");

        System.out.println("File selected successfully");

        WebElement currentA= driver.findElement(By.xpath("//textarea[@class='form-control']"));
        currentA.sendKeys("Tamilnadu");

        Object o = j.executeScript("window.scrollBy(0,250);");
        // Scroll down

// ---------- STATE ----------
        WebElement stateInput = driver.findElement(By.id("react-select-3-input"));
        stateInput.sendKeys("Uttar Pradesh");
        stateInput.sendKeys(Keys.ENTER);

// ---------- CITY ----------
        WebElement cityInput = driver.findElement(By.id("react-select-4-input"));
        cityInput.sendKeys("Lucknow");
        cityInput.sendKeys(Keys.ENTER);

// Submit
        WebElement submit = driver.findElement(By.id("submit"));
        submit.click();
        WebElement successMsg = driver.findElement(
                By.xpath("//div[@id='example-modal-sizes-title-lg']")
        );

        String actualText = successMsg.getText();
        String expectedText = "Thanks for submitting the form";

// Assertion
        Assert.assertEquals(actualText, expectedText);

        System.out.println("Form submitted successfully - Message verified");

    }
    @AfterTest
    public void close() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }
}
