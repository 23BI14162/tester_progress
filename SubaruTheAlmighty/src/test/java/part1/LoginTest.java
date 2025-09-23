package part1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class LoginTest {
    WebDriver driver;

    @BeforeClass
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

    }

    @AfterClass
    public void tearDown() {
       // driver.quit();
    }

    @Test
    public void testLoginIntoApplication() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.err.println("got interrupted " + e.getMessage());
            var x = Thread.currentThread();
            x.interrupt();
        }
        var username = driver.findElement(By.name("username"));
        var password = driver.findElement(By.name("password"));

        username.sendKeys("Admin");
        password.sendKeys("admin123");
        driver.findElement(By.tagName("button")).click();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.err.println("got interrupted " + e.getMessage() );
            var x = Thread.currentThread();
            x.interrupt();
        }

        String actual = driver.findElement(By.tagName("h6")).getText();
        String expected = "Dashboard";
        Assert.assertEquals(actual, expected);


    }
}