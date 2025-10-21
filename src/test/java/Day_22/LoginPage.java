package Day_22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver;
	//Constructor
	LoginPage(WebDriver driver){
		this.driver = driver;
	}
	
	//Locators
	By text_username_locator = By.xpath("//input[@placeholder='Username']");
	By text_password_locator = By.xpath("//input[@placeholder='Password']");
	By text_button_locator = By.xpath("//button[normalize-space()='Login']");
	
	//Action methods
	public void setUserName(String user) {
		driver.findElement(text_username_locator).sendKeys(user);
	}
	
	public void setUserPassword(String password) {
		driver.findElement(text_password_locator).sendKeys(password);
	}
	
	public void clickLogin() {
		driver.findElement(text_button_locator).click();
	}

}
