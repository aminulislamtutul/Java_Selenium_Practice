package Day_5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		//get(URL) - opens the URL on the browser
		driver.get("https://demo.nopcommerce.com/register");
		driver.manage().window().maximize();
		
		//isDisplayed() - we can check display status of the element
		//Way-1
		WebElement logo = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		//logo.isDisplayed();
		System.out.println("Display status of logo: "+logo.isDisplayed());
		//Way-2
		//WebElement status = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']")).isDisplayed();
		//System.out.println(status);
		
		//isEnabled() - we can check enable/disable status of the element/operational element
		boolean status = driver.findElement(By.xpath("//input[@id='FirstName']")).isEnabled();
		System.out.println(status);
		
		//isSelected() - we can use to check the element is selected or not
		WebElement maleRadio = driver.findElement(By.xpath("(//input[@id='gender-male'])[1]"));
		WebElement femaleRadio = driver.findElement(By.xpath("(//input[@id='gender-female'])[1]"));
		
		System.out.println("Before selectio..........");
		System.out.println(maleRadio.isSelected());  //false
		System.out.println(femaleRadio.isSelected());//false
		
		System.out.println("After selectio Male..........");
		maleRadio.click();
		
		System.out.println(maleRadio.isSelected());  //true
		System.out.println(femaleRadio.isSelected());//false
		

	}

}
