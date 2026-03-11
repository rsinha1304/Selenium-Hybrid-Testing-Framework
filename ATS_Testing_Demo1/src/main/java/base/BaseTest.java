package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import config.ConfigReader;
import driver.DriverFactory;
import driver.DriverManager;
import reports.ExtentManager;

public class BaseTest {
	
	@BeforeMethod
    public void setup() {

        DriverFactory.initDriver();
        DriverManager.getDriver().get(ConfigReader.get("url"));
    }

    @AfterMethod
    public void tearDown() {
    	
    	ExtentManager.getInstance().flush();

        DriverManager.getDriver().quit();
    }

}
