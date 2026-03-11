package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	
	 public static void initDriver() {

	        WebDriver driver = null;

	        String browser = ConfigReader.get("browser");

	        if(browser.equalsIgnoreCase("chrome")) {
	        	WebDriverManager.chromedriver().setup();
	            driver = new ChromeDriver();
	        }

	        driver.manage().window().maximize();

	        DriverManager.setDriver(driver);
	    }

}
