package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import pagepkg.FbLoginPage;

public class FbLoginTest extends BaseClass{
	@Test
	public void test() {
		
		login.setValues("abc@gmail.com", "abc@123");
		login.loginClick();
	}
	@Test
	public void titletest() {
		
		String actualtitle=login.titleVerify();
		Assert.assertEquals(actualtitle, "Facebook","Title mismatch");
		
	}
	//@Test
	//public void logoTest() {
	//	boolean status= login.logoDisplay();
	//	Assert.assertTrue( status,"not displayed");
	//}
	

}
