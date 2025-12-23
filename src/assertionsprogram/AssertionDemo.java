package assertionsprogram;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class AssertionDemo {
	ChromeDriver driver;
	@BeforeTest
	
	public void setup() {
	driver=new ChromeDriver();

	driver.get("https://www.ebay.com/");
	driver.manage().window().maximize();
	}
	@Test
	public void title() {
		String actualtle=driver.getTitle();
		//System.out.println(actualtle);
		String exp="Electronics, Cars, Fashion, Collectibles & More | eBay";
		Assert.assertEquals(actualtle, exp,"title mismatched");
		System.out.println("end");
		
	}
	
}
