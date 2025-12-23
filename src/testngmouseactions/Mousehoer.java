package testngmouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Mousehoer {
		ChromeDriver driver;
		@BeforeTest
		
		public void setup() {
		driver=new ChromeDriver();

		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
		}
		@Test
		public void testsetup() {
			//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
			WebElement ob=driver.findElement(By.xpath("(//a[contains(text(),'Electronics')])[1]"));
			Actions act=new Actions(driver);
			act.moveToElement(ob).perform();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Smartphones and accessories')]"))).click();
			//driver.findElement(By.xpath("//a[contains(text(),'Smartphones and accessories')]")).click();
			
		}

}
