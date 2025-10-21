package Day_1;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
//1) Launch browser
//2) Open URL (https://demo.nopcommerce.com/)
//3) Validate title should be "nopCommerce demo store. Home page title"
//4) Close browser

public class FirstTestCases {
	public static void main(String [] args) {
	//1) Launch browser
	//ChromeDriver driver = new ChromeDriver(); //ChromeDriver Constructor - a chrome browser running on the local machine
	WebDriver driver = new ChromeDriver();
	
	//2) Open URL (https://demo.nopcommerce.com/)
	driver.get("https://demo.nopcommerce.com/");
	
	//3) Validate title should be "nopCommerce demo store. Home page title"
	String actualTitle = driver.getTitle();
	if(actualTitle.equals("nopCommerce demo store. Home page title")) {
		System.out.println("Test Cases Passed");
	}else {
		System.out.println("Test Cases Failed");
	}
	//4) Close browser
	driver.close();
	//driver.quit();
	

 }
}
