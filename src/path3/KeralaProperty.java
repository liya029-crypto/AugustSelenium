package path3;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaProperty 
{
	ChromeDriver driver;

	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	@Test
	public void test() {
		driver.findElement(By.xpath("//input[@name='ulogin']")).sendKeys("abc@gmail.com");
		
		driver.findElement(By.xpath("//input[@name='upass']")).sendKeys("abc@123");
		driver.findElement(By.xpath("//input[@id='sub_logbtn']")).click();
	}
	@After
	public void tearDown() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.quit();
	}
}
	
