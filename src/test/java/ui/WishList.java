package ui;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class WishList {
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
    public void testWishList() {
        driver.get("https://magento.softwaretestingboard.com/women/tops-women.html");
        driver.findElement(By.xpath("//*[@id=\"maincontent\"]/div[3]/div[1]/div[4]/ol/li[2]/div/div/div[4]/div/div[2]/a[1]")).click();
        
  }
}


//driver.findElement(By.xpath("//*[@id=\"option-label-size-143-item-166\"]")).click();

