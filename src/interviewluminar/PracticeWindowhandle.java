package interviewluminar;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PracticeWindowhandle {
	WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/popup.php");
		driver.manage().window().maximize();
	}
	@Test
	public void test() {
		String parentwdw=driver.getWindowHandle();
		System.out.println(driver.getTitle());
		driver.findElement(By.xpath("//*[contains(text(),'Click Here')]")).click();
		Set<String> windows=driver.getWindowHandles();
		for(String handle:windows)
			if(!handle.equals(parentwdw)) {
			driver.switchTo().window(handle);
		
			driver.findElement(By.xpath("//input[@name='emailid']")).sendKeys("abc@gmail.com");
		}
	}

}
