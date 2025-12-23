package interviewluminar;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDemo {

ChromeDriver driver;
@Before
public void login() {
driver=new ChromeDriver();

		driver.get("https://demo.nopcommerce.com/");
}
		@Test
		public void selectdemo()
		{
		Select drpdwn=new Select(driver.findElement(By.xpath("//select[@id='customerCurrency']")));
		drpdwn.selectByVisibleText("Euro");
	}

}
