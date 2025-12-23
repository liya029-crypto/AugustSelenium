package day5luminar;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandledemo {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("file:///E:/abcd.html");
		
	}
	@Test
	public void test() {
		driver.findElement(By.xpath("//input[@value='Display alert box']")).click();
		Alert a=driver.switchTo().alert();
		System.out.println(a.getText());
		a.accept();
		driver.findElement(By.xpath("//input[@ name='firstname']")).sendKeys("abc");
		driver.findElement(By.xpath("//input[@ name='lastname']")).sendKeys("abc123");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
	}

}
