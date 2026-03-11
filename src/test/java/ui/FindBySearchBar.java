package ui;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class FindBySearchBar {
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
    public void testFindBySearchBar() {
        driver.get("https://magento.softwaretestingboard.com/customer/account/");
        driver.findElement(By.xpath("//*[@id=\"search\"]")).sendKeys("jacket");
        driver.findElement(By.xpath("//*[@id=\"search_mini_form\"]/div[2]/button")).click();
  }
}

