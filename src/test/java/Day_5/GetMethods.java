package Day_5;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		//get(URL) - opens the URL on the browser
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		//get(title) - returns of the page title.
		System.out.println(driver.getTitle());
		
		//getCurrentUrl() - returns URL of the page
		System.out.println(driver.getCurrentUrl());
		
		//getPageSource() - returns source code of the page
		//System.out.println(driver.getPageSource());
		
		//getWindowHandle() - returns ID of the single browser window
		String windowId = driver.getWindowHandle();
		System.out.println("Window ID is: "+windowId);
		
		//getWindowsHandles() - returns ID's of the multiple browser windows
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		
		Set<String>windowsIds = driver.getWindowHandles();
		System.out.println("Window IDs is: "+windowsIds);
		
		//Browser close
		//close() - one windows close at a time
		//quit() - all windows close at a time
		driver.quit();

	}

}
