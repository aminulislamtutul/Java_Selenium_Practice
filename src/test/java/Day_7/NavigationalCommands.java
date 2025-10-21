package Day_7;

import java.net.MalformedURLException;
//import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationalCommands {

	public static void main(String[] args) throws MalformedURLException {
		WebDriver driver = new ChromeDriver();
		
		//driver.get("https://demo.nopcommerce.com"); //Accepts URL only in the String format
		
		//driver.navigate().to("https://demo.nopcommerce.com");
		
		
		//URL myUrl = new URL("https://demo.nopcommerce.com");
		//driver.navigate().to(myUrl);
		
		driver.navigate().to("https://demo.nopcommerce.com");
		driver.navigate().to("https://tutorialsninja.com/demo/");
		
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl()); //https://demo.nopcommerce.com
		
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl()); //https://tutorialsninja.com/demo/
		
		driver.navigate().refresh();

	}

}
