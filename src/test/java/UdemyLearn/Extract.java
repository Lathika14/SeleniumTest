package UdemyLearn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Extract {
    WebDriver driver;
    @BeforeTest
    public void openChrome() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(1));
        driver.get("https://edition.cnn.com/");
        driver.manage().window().maximize();
    }
    @Test
    public void FindNumberOfLinks(){
        //Total number of links
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        System.out.println("number of links : "+allLinks.size());

        // extract url and text of specific link - 6
        WebElement sixthLink = allLinks.get(5);
        System.out.println("6th text of link : " +sixthLink.getText());
        System.out.println("6th url of the link : "+sixthLink.getAttribute("href"));

    }
    @AfterTest
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(2000);
        driver.quit();
    }
}
