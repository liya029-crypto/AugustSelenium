package nooflinks4;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownHandle {
	ChromeDriver driver;

	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
}
	@Test
	public void drop() {
		WebElement dayDropdown=driver.findElement(By.xpath("//*[contains(@name,'DOB_Day')]"));
		Select day=new Select(dayDropdown);
		day.selectByVisibleText("02");
		 WebElement monthDropdown = driver.findElement(By.xpath("//*[contains(@name,'DOB_Month')]"));
	        Select month = new Select(monthDropdown);
	        month.selectByValue("02");  // Select February
	        WebElement yearDropdown = driver.findElement(By.xpath("//*[contains(@name,'DOB_Year')]"));
	       Select year = new Select(yearDropdown);
	        year.selectByIndex(01);  		
	}      

}
