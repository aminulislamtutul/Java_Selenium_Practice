package Day_11;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1. Find total number of rows in a table
		int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size(); //Multiple table on your WebPage
		//int rows = driver.findElements(By.tagName("tr")).size(); //Single table on your WebPage
		System.out.println("Number of rows is: "+rows);
		
		//2. Find total number of columns in a table
		int columns = driver.findElements(By.xpath("//table[@name='BookTable']//tr[1]/th")).size();
		System.out.println("Number of columns is: "+columns);
		
		//3. Read data from specific row and column (ex: 5th row and 1st column)
		String bookName = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
		System.out.println("5th row and 1st column is: "+bookName);
		

	}

}
