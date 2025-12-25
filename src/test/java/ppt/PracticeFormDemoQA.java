package ppt;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

public class PracticeFormDemoQA {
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

            WebElement num= driver.findElement(By.xpath("//input[@id='userNumber']"));
            num.sendKeys("4511111111111");

        WebElement date= driver.findElement(By.id("dateOfBirthInput"));
        date.click();

        date.sendKeys("14 feb 2004  ", Keys.ENTER);

        WebElement sub= driver.findElement(By.xpath
                ("//*[@id='subjectsContainer']/div/div[1]"));
        sub.click();
sub.sendKeys("Eglish");
Thread.sleep(1000);
sub.sendKeys(Keys.ENTER);

        WebElement hobi= driver.findElement(By.xpath
                ("//label[text()='Sports']"));
        hobi.click();

            WebElement upload = driver.findElement(By.xpath("//input[@id='uploadPicture' and @type='file']"));
            upload.click();
            Thread.sleep(3000);
            StringSelection selection = new StringSelection("C:\\Users\\rajub\\Downloads\\sampleFile.jpeg");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection,null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            Thread.sleep(3000);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);

            System.out.println("file upload successfully");

            j.executeScript("window.scrollBy(0,250);");
            WebElement currentA= driver.findElement(By.xpath("//textarea[@class='form-control']"));
            currentA.sendKeys("Tamilnadu");


           WebElement SelectSate = driver.findElement(By.xpath("//div[text()='Select State']"));
           Select select=new Select(SelectSate);
           select.selectByVisibleText("NCR");

            WebElement Selectcity = driver.findElement(By.xpath("//div[text()='Select City']"));
            Select select1=new Select(Selectcity);
            select1.selectByVisibleText("Delhi");

            j.executeScript("window.scrollBy(0,200);");
            WebElement summit= driver.findElement(By.xpath("//button[@id='submit']"));
            summit.click();

        }
        @AfterTest
        public void close() throws InterruptedException {
            Thread.sleep(3000);
            driver.quit();
        }
    }


