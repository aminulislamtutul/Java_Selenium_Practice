package Day_13;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickAction {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.w3schools.com/TAgs/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		driver.manage().window().maximize();
		
		//Switch Frame
		driver.switchTo().frame("iframeResult");
		

		WebElement box1 = driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement box2 = driver.findElement(By.xpath("//input[@id='field2']"));
		WebElement button = driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		
		//Clear the box1 
		box1.clear();
		box1.sendKeys("Welcome");
		
		//Double click actions
		
		Actions act = new Actions(driver);
		act.doubleClick(button).perform();
		
		//Validation : box2 should contains "Welcome"
		if(box2.getText().equals("Welcome")) {
			System.out.println("Text Copied....");
		}else {
			System.out.println("Text Not Copied Properly....");
		}

	}

}
