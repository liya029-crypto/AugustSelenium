package loginvalidation;


import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ValidateLogin {
	
		ChromeDriver driver;

		@BeforeTest
		public void setup() {
			driver=new ChromeDriver();
		
			driver.get("https://keralaproperty.in/member/login/");
		}
		@Test
		
		public void test() {
			WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
			//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.findElement(By.xpath("//input[@name='ulogin']")).sendKeys("liya1234@gmail.com");
			driver.findElement(By.xpath("//input[@name='upass']")).sendKeys("#Liya@123");
			driver.findElement(By.xpath("//input[@id='sub_logbtn']")).click();
		
			String exp="https://keralaproperty.in/member/myhome/";
			mywait.until(ExpectedConditions.urlToBe(exp));
			String actual=driver.getCurrentUrl();
			Assert.assertEquals(actual, exp);
		}
		@AfterTest
		public void tearDown() throws InterruptedException
		{
			Thread.sleep(3000);
			driver.quit();
		}
	}
		


