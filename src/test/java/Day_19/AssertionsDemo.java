package Day_19;

import org.testng.annotations.Test;

import junit.framework.Assert;

public class AssertionsDemo {
	@Test
	void testTitle() {
		String exp_title = "Opencart";
		String act_title = "Openshort";
		
//		if(exp_title.equals(act_title)) {
//			System.out.println("Test passed");
//		}else {
//			System.out.println("Test Failed");
//		}
		
		Assert.assertEquals(exp_title, act_title);
	}

}
