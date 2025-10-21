package Day_19;

import org.testng.annotations.AfterClass;
//import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
//import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGAnnotations {
//	@BeforeMethod
//	void login() {
//		System.out.println("This is login....");
//	}
//	@Test (priority=1)
//	void search() {
//		System.out.println("This is Search....");
//	}
//	@Test (priority=2)
//	void advancedsearch() {
//		System.out.println("This advancesearch....");
//	}
//	@AfterMethod
//	void logout() {
//		System.out.println("This is logout....");
//	}
	@BeforeClass
	void login() {
		System.out.println("This is login....");
	}
	@Test (priority=1)
	void search() {
		System.out.println("This is Search....");
	}
	@Test (priority=2)
	void advancedsearch() {
		System.out.println("This advancesearch....");
	}
	@AfterClass
	void logout() {
		System.out.println("This is logout....");
	}

}
