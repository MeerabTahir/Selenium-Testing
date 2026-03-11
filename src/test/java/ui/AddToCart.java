package ui;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AddToCart {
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
    public void testAddToCart() {
        driver.get("https://magento.softwaretestingboard.com/women/tops-women/hoodies-and-sweatshirts-women.html");
        driver.findElement(By.xpath("//*[@id=\"maincontent\"]/div[3]/div[1]/div[4]/ol/li[1]/div/a/span/span/img")).click();
        driver.findElement(By.xpath("//*[@id=\"option-label-size-143-item-167\"]")).click();
        driver.findElement(By.xpath("//*[@id=\"option-label-color-93-item-52\"]")).click();
        driver.findElement(By.xpath("//*[@id=\"product-addtocart-button\"]")).click();
        
  }
    @Test
    public void testAddToCartWithoutSize() {
        driver.get("https://magento.softwaretestingboard.com/women/tops-women/hoodies-and-sweatshirts-women.html");
        driver.findElement(By.xpath("//*[@id=\"maincontent\"]/div[3]/div[1]/div[4]/ol/li[1]/div/a/span/span/img")).click();
        driver.findElement(By.xpath("//*[@id=\"option-label-color-93-item-52\"]")).click();
        driver.findElement(By.xpath("//*[@id=\"product-addtocart-button\"]")).click();
        
  }
    
}



