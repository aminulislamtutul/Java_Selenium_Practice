package Day_4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathDemo {
	public static void main(String [] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		
		//Relative XPath
		//Single Relative XPath
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("Macbook");
		//Multiple Relative XPath
		driver.findElement(By.xpath("//input[@placeholder='Search'][@name='search']")).sendKeys("Macbook");
		//XPath with and Operator
		driver.findElement(By.xpath("//input[@placeholder='Search' and @name='search'] ")).sendKeys("Macbook");
		//XPath with or Operator
		driver.findElement(By.xpath("//input[@placeholder='Search' or @name='search'] ")).sendKeys("Macbook");
		//XPath with text()
		driver.findElement(By.xpath("//*[text()='MacBook']")).sendKeys("Macbook");
		//XPath with contains() - particularly value of the attribute
		driver.findElement(By.xpath("//input[contains(@placeholder,'sea')]")).sendKeys("Macbook");
		//XPath with starts-with()
		driver.findElement(By.xpath("//input[starts-with(@placeholder,'sea')]")).sendKeys("Macbook");
		
		//Absolute  XPth
		driver.findElement(By.xpath("/html[1]/body[1]/header[1]/div[1]/div[1]/div[2]/div[1]/input[1]")).sendKeys("Macbook");
		
		//Combination of chained XPath
		//div[@id='logo']/a/img
		
		
	}

}
