package ui;

import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest {
    public static String browser = "Chrome";
    public static WebDriver driver;

    @Before
    public void setUp() {
        if (browser.equals("Chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browser.equals("Edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }
    }

    @Test
    public void testValidLogin() {
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        driver.findElement(By.name("username")).sendKeys("meerabt041");
        driver.findElement(By.name("password")).sendKeys("meerab1234");
        driver.findElement(By.xpath("//*[@id=\"loginPanel\"]/form/div[3]/input")).click();

        // ✅ Assert: Check if Sign Out link is visible (means login success)
        boolean isLoggedIn = driver.findElements(By.xpath("//*[@id=\"showOverview\"]/h1")).size() > 0;
        assertTrue("Login failed - not found", isLoggedIn);
    }

//    @Test
//    public void testInvalidEmail() {
//        driver.get("https://magento.softwaretestingboard.com/customer/account/login/");
//        driver.findElement(By.id("email")).sendKeys("sana@gmail.com"); // invalid email
//        driver.findElement(By.id("pass")).sendKeys("sana@123");
//        driver.findElement(By.id("send2")).click();
//
//        // ✅ Assert: Check if error message is shown
//        boolean isErrorDisplayed = driver.findElements(By.xpath("//*[@id=\"maincontent\"]/div[2]/div[2]/div/div/div")).size() > 0;
//        assertTrue("Expected error message for invalid email not found", isErrorDisplayed);
//    }
//
//    @Test
//    public void testInvalidPassword() {
//        driver.get("https://magento.softwaretestingboard.com/customer/account/login/");
//        driver.findElement(By.id("email")).sendKeys("sana124@gmail.com");
//        driver.findElement(By.id("pass")).sendKeys("wrongpass"); // invalid password
//        driver.findElement(By.id("send2")).click();
//
//        boolean isErrorDisplayed = driver.findElements(By.xpath("//*[@id=\"maincontent\"]/div[2]/div[2]/div/div/div")).size() > 0;
//        assertTrue("Expected error message for invalid password not found", isErrorDisplayed);
//    }
//
//    @Test
//    public void testInvalidEmailAndPassword() {
//        driver.get("https://magento.softwaretestingboard.com/customer/account/login/");
//        driver.findElement(By.id("email")).sendKeys("invalid@gmail.com");
//        driver.findElement(By.id("pass")).sendKeys("invalid123");
//        driver.findElement(By.id("send2")).click();
//
//        boolean isErrorDisplayed = driver.findElements(By.xpath("//*[@id=\"maincontent\"]/div[2]/div[2]/div/div/div")).size() > 0;
//        assertTrue("Expected error message for invalid email and password not found", isErrorDisplayed);
//    }
}
