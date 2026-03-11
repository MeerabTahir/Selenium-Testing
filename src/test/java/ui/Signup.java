package ui;
import org.junit.Before;

import static org.junit.Assert.assertTrue;

import org.junit.After;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Signup {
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
    public void testSignup() {
        driver.get("https://magento.softwaretestingboard.com/customer/account/create/");
        driver.findElement(By.xpath("//*[@id=\"firstname\"]")).sendKeys("Sana");
        driver.findElement(By.xpath("//*[@id=\"lastname\"]")).sendKeys("Ali");
        driver.findElement(By.xpath("//*[@id=\"email_address\"]")).sendKeys("sanaali@gmail.com");
        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("sana@123");
        driver.findElement(By.xpath("//*[@id=\"password-confirmation\"]")).sendKeys("sana@123");
        driver.findElement(By.xpath("//*[@id=\"form-validate\"]/div/div[1]/button")).click();
        
        boolean isSignedUp = driver.findElements(By.xpath("/html/body/div[2]/main/div[2]/div[1]/div[1]/h1")).size() > 0;
        assertTrue("Signup failed - 'Contact Info' not found", isSignedUp);

    }
    
    @Test
    public void testInInvalidConfirmPassword() {
        driver.get("https://magento.softwaretestingboard.com/customer/account/create/");
        driver.findElement(By.xpath("//*[@id=\"firstname\"]")).sendKeys("Sana");
        driver.findElement(By.xpath("//*[@id=\"lastname\"]")).sendKeys("Ali");
        driver.findElement(By.xpath("//*[@id=\"email_address\"]")).sendKeys("sanaali@gmail.com");
        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("sana@123");
        driver.findElement(By.xpath("//*[@id=\"password-confirmation\"]")).sendKeys("sana123");
        driver.findElement(By.xpath("//*[@id=\"form-validate\"]/div/div[1]/button")).click();
        
        boolean isSignedUp = driver.findElements(By.xpath("//*[@id=\"password-confirmation-error\"]")).size() > 0;
        assertTrue("Signup Failed - 'Error message fo wrong password' is not found", isSignedUp);

    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
