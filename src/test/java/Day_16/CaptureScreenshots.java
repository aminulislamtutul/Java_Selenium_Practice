package Day_16;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenshots {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
//		//1) Full page screenshot
//		TakesScreenshot ts = (TakesScreenshot)driver;
//		File sourcefile = ts.getScreenshotAs(OutputType.FILE);
//		//File targetfile = new File("C:\\Automation\\eclipse-workspace\\SeleniumPractice\\Screenshots\\fullpage.png");
//		File targetfile = new File(System.getProperty("user.dir")+"\\Screenshots\\fullpage.png");
//		
//		sourcefile.renameTo(targetfile);
		
		//2) Capture the screenshot of specific section
		WebElement featureProducts = driver.findElement(By.xpath("//div[@class='product-grid home-page-product-grid']"));
		File sourcefile = featureProducts.getScreenshotAs(OutputType.FILE);
		File targetfile = new File(System.getProperty("user.dir")+"\\Screenshots\\featureProducts.png");
		sourcefile.renameTo(targetfile);
		
		driver.quit();

	}

}
