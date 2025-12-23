package Junitluminar;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://en-gb.facebook.com/");
	}
	@Test
	public void login() {
		WebElement username=driver.findElement(By.name("email"));
		username.sendKeys("liya029@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("2908198");
		driver.findElement(By.name("login")).click();
	}
	

}
