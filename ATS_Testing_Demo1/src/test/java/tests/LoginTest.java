package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import Utils.ScreenshotUtils;
import base.BaseTest;
import config.ConfigReader;
import driver.DriverManager;
import pages.LoginPage;
import reports.ExtentManager;

public class LoginTest extends BaseTest{
	
	 @Test
	    public void verifyLogin() {

	        LoginPage login = new LoginPage();

	        login.login(ConfigReader.get("username"), ConfigReader.get("password"));
	        
	        
	    }
	 
	 @Test
	    public void verifyHomePageTitle() {
		 
		 WebDriver driver=DriverManager.getDriver();

	        ExtentTest test = ExtentManager.getInstance()
	                .createTest("Verify Home Page Title");

	        String actualTitle = DriverManager.getDriver().getTitle();

	        try {

	            Assert.assertEquals(actualTitle, "ATS - Applicant Tracking System");

	            test.pass("Title verified successfully");

	        } catch (AssertionError e) {

	            ScreenshotUtils.captureScreenshot(driver, "pageTitleIncorrect");

	            test.fail("Title verification failed");

	            throw e;
	        }
	 }

}
