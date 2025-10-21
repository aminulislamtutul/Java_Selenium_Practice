package Day_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSLocator {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//CSS - Locator
		
		//Tag and id combination - tag#id
		//driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("Apple Macbook Pro");
		
		//tag and class combination - tag.className
		driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("Apple Macbook Pro");
		
		//Tag Attribute - tag[attribute="Value"]
		driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("Apple Macbook Pro");
		
		//Tag class attribute - tag.classname[attribute="value"]
		driver.findElement(By.cssSelector("input.search-box-text[placeholder='Search store']")).sendKeys("Apple Macbook Pro");
		
		
		
		//Browser Close
		driver.close();

	}

}
