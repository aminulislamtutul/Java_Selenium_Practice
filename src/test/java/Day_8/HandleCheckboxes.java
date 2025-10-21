package Day_8;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckboxes {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1. Select specific check box
		//driver.findElement(By.xpath("//input[@id='sunday']")).click();
		
		//2. Select all check box
		List<WebElement>checkboxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
//		for(int i=0; i<checkboxes.size(); i++) {
//			checkboxes.get(i).click();
//		}
//	
		//3. Select last three check box
//		for(int i=4; i<checkboxes.size(); i++) {
//			checkboxes.get(i).click();
//			
//		}
		//4. Select first three check box
//		for (int i=0; i<3; i++) {
//			checkboxes.get(i).click();
//		}
		//5. Un-select check boxes if there are selected
		for (int i=0; i<3; i++) {
			checkboxes.get(i).click();
	}
		Thread.sleep(3000);
		for(int i=0; i<checkboxes.size(); i++) {
			if(checkboxes.get(i).isSelected()) {
				checkboxes.get(i).click();
			}
			
		}
		
		
	}

}
