package assertionsprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ReddifAssertion {

		ChromeDriver driver;
		@BeforeTest
		
		public void setup() {
		driver=new ChromeDriver();

		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		}
		@Test
		public void logo() {
			boolean actualstatus=driver.findElement(By.xpath("//img[@title='Rediffmail']")).isDisplayed();
			
			Assert.assertTrue(actualstatus,"logo not displayed");
			System.out.println("is displayed");
		}
		@Test
		public void buttonclicked() {
			boolean radio=driver.findElement(By.xpath(" //input[@value='m']")).isSelected();
			Assert.assertTrue( radio,"logo not displayed");
			System.out.println("is selected");
			
		}
		@Test
		public void buttonenabled() {
			boolean register=driver.findElement(By.xpath(" //input[@id='Register']")).isEnabled();
			Assert.assertTrue(register,"logo not enabled");
			System.out.println("is enabled");
			
		}
		

}
