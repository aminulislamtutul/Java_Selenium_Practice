package Day_20;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class DataProviderDemo {
	WebDriver driver;
	
	@BeforeClass
	void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	@Test(dataProvider="dp")
	void testLogin(String email, String password) {
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		
		boolean status = driver.findElement(By.xpath("//h2[normalize-space()='My Account']")).isDisplayed();
		if(status==true) {
			driver.findElement(By.xpath("(//a[@class='list-group-item'][normalize-space()='Logout'])[1]")).click();
			Assert.assertTrue(true);
		}else {
			Assert.fail();
		}
	}
	@AfterClass
	void tearDown() {
		driver.close();
	}
	@DataProvider(name="dp")
	Object[][] loginData(){
		Object data[][]= {
				{"abc@gmail.com","test123"},
				{"xyz@gmail.com","test123"},
				{"aminulislam.mywork@gmail.com","admin123"},
				{"demo@gmail.com","test123"},
				
		};
		return data;
	}


}
