
package ui;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class xpath {
    public static String browser = "Edge";
    public static WebDriver driver;
	public static void main(String[] args) {
        if(browser.equals("Chrome")) {
        	WebDriverManager.chromedriver().setup();
    		driver = new ChromeDriver();
        }
        else if(browser.equals("Edge")){
        	WebDriverManager.edgedriver().setup();
        	driver = new EdgeDriver();
        }

		driver.get("http://localhost:3000/");
        driver.findElement(By.xpath("/html/body/div/div/div/div/div[1]/div/div/div/input")).sendKeys("meerabt041@gmail.com");
        }

}

