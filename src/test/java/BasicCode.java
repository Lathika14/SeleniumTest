import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class BasicCode {

WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver=new ChromeDriver();
        driver.manage().window().maximize();

    }

    @AfterMethod
    public void tearDown() {
        driver.close();
    }

    @Test
    public void GoogleLike(){

        driver.get("https://demoqa.com/buttons");
        Actions actions = new Actions(driver);

        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,250);");
        WebElement doubleC=driver.findElement(By.id("doubleClickBtn"));
        actions.doubleClick(doubleC).perform();

        WebElement rightCLick=driver.findElement(By.id("rightClickBtn"));
        actions.contextClick(rightCLick).perform();

        WebElement clickMe=driver.findElement(By.xpath("//button[text()='Click Me']"));
        actions.click(clickMe).perform();

        WebElement message = driver.findElement(By.id("dynamicClickMessage"));
        Assert.assertEquals(message.getText(), "You have done a dynamic click");

        WebElement message1 = driver.findElement(By.id("doubleClickMessage"));
        Assert.assertEquals(message1.getText(), "You have done a double click");

        WebElement message2 = driver.findElement(By.id("rightClickMessage"));
        Assert.assertEquals(message2.getText(), "You have done a right click");


    }

}
