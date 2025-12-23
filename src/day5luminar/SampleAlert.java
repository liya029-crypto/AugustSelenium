package day5luminar;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class SampleAlert {
	ChromeDriver driver;
	@Before
		public void setup() {
			driver=new ChromeDriver();
			driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		}
	@Test
	public void test() throws InterruptedException 
	{
		/*driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		Alert myalert=driver.switchTo().alert();
		System.out.println(myalert.getText());
		Thread.sleep(3000);
		myalert.accept();*/
		driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		Alert myalert=driver.switchTo().alert();
		System.out.println(myalert.getText());
		Thread.sleep(3000);
		//myalert.accept();
		myalert.sendKeys("welcome");
		Thread.sleep(3000);
		myalert.accept();
	}
	
	@After
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}
	

}
