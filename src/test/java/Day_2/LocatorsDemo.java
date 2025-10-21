package Day_2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class LocatorsDemo {
	public static void main(String [] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//name - locator
		//driver.findElement(By.name("q")).sendKeys("Apple MacBook Pro");
		
		//id - locator
		//driver.findElement(By.id("small-searchterms")).sendKeys("Apple MacBook Pro");
		
		//link text or partial link text - locator
		//driver.findElement(By.linkText("Register")).click();
		//driver.findElement(By.partialLinkText("Regist")).click();
		
		//className - locator
		
		//tagName - locator
		//List<WebElement>links = driver.findElements(By.tagName("a"));
		//System.out.println("Total number of links: " +links.size());
		
		//Example-2 for tagName
		List<WebElement>images = driver.findElements(By.tagName("img"));
		System.out.println("Total number of images: "+images.size());
		
		
	}

}
