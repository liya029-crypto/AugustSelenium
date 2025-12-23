package iframepack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class IframeDemo {
	WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://vinothqaacademy.com/iframe/");
	
		driver.manage().window().maximize();
	}
	@Test
	public void test() {
		driver.switchTo().frame("employeetable");
		driver.findElement(By.xpath("//*[@id=\"nameInput\"]")).sendKeys("hai");
		driver.switchTo().defaultContent();
	}

}
