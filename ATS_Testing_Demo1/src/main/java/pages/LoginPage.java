package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import driver.DriverManager;

public class LoginPage {
	
	WebDriver driver = DriverManager.getDriver();

    By username = By.name("email");
    By password = By.name("password");
    By loginBtn = By.xpath("//button[text()='Sign in']");

    public void login(String user, String pass) {

        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }

}
