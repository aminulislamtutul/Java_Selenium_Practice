package Day_17;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();
		
		List<WebElement>links = driver.findElements(By.tagName("a"));
		System.out.println("Total number of links: "+links.size());
		
		int numberOfBrokenLinks = 0;
		for(WebElement linkElement:links) {
			String hrefattvalue = linkElement.getAttribute("href");
			if(hrefattvalue==null || hrefattvalue.isEmpty()) {
				System.out.println("href attribute value is null or empty.So not possible to ckeck");
				continue;
			}
			try {
			URL linkUrl = new URL(hrefattvalue); //converted href value from string to URL form
			HttpURLConnection connection = (HttpURLConnection) linkUrl.openConnection(); //open connection to the server
			connection.connect(); //connect to server and sent request the server
			
			if(connection.getResponseCode()>=400) {
				System.out.println(hrefattvalue+"=====> Broken link");
				numberOfBrokenLinks++;
			}else {
				System.out.println(hrefattvalue+"=====> Not a broken link");
			}
		}catch(Exception e) {
				
			}
		}
		System.out.println("Number of broken links: "+numberOfBrokenLinks);

	}

}
