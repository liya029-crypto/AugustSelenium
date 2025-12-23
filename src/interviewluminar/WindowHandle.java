package interviewluminar;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandle {
	WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/popup.php");
		driver.manage().window().maximize();
	}
	@Test
	public void test() {
		String parent=driver.getWindowHandle();
		driver.findElement(By.xpath("//*[contains(text(),'Click Here')]")).click();
		Set<String> mulwindows=driver.getWindowHandles();
		for(String window:mulwindows) {
			if(!window.equalsIgnoreCase(parent)) {
driver.switchTo().window(window);
driver.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("cgcg");
driver.findElement(By.xpath("/html/body/form/table/tbody/tr[6]/td[2]/input")).click();
			}
			
		}
	}

}
