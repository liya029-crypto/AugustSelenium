package interviewluminar;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class GettextvsGetAttributeValue {
	WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://admin-demo.nopcommerce.com/login?returnUrl=%2Fadmin%2F");
	}
	@Test
	public void test() throws InterruptedException {
		WebElement email=driver.findElement(By.xpath("//*[@id=\"Email\"]"));
		email.sendKeys("admin@yourstore.com");
		String actualvalue=email.getAttribute("value");
		String expected="admin@yourstore.com";
		Assert.assertEquals(actualvalue,expected,"mismatch");
		
		
	}
	

}
