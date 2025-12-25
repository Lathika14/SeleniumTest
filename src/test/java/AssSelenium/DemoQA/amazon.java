package AssSelenium.DemoQA;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class amazon {
    WebDriver driver;

    @BeforeTest
    public void openChrome() {
        driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
    }

    @Test
    public void testSearch() throws IOException, InterruptedException {
        // Search for "Wireless Mouse"
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.sendKeys("Wireless Mouse");
        searchBox.sendKeys(Keys.ENTER);

        // Wait a little for page to load
        Thread.sleep(2000);

        // Verify page title contains "Wireless Mouse"
        String pageTitle = driver.getTitle();
        System.out.println("Page Title: " + pageTitle);
        Assert.assertTrue(pageTitle.contains("Wireless Mouse"), "Title does not contain 'Wireless Mouse'");

        // Take screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;
        File srcFile = ts.getScreenshotAs(OutputType.FILE);
        Files.copy(srcFile.toPath(), Paths.get("mouse_search.png"));
        System.out.println("Screenshot saved as mouse_search.png");
    }

    @AfterTest
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(2000);
        driver.quit();
    }
}

//TakesScreenshot ts = (TakesScreenshot) driver;
//File src = ts.getScreenshotAs(OutputType.FILE);
//File dest = new File("mouse_search.png");
//        Files.copy(src.toPath(), dest.toPath());
//
//        System.out.println("Screenshot saved as mouse_search.png");
//
//// 5. Close Browser
//        driver.quit();