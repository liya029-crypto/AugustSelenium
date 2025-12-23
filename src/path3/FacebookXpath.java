package path3;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookXpath {
	ChromeDriver driver;
	@Before
	public void face() {
		driver=new ChromeDriver();
		driver.get("https://en-gb.facebook.com/");	
	}
	@Test
	public void facebook() {
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("abc@123");
		driver.findElement(By.xpath("//button[@id='loginbutton']")).click();
	}

}
