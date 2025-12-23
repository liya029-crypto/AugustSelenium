package nooflinks4;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyTextReddiff {
	ChromeDriver driver;

	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");

}
	@Test
	public void verifytext() {
		WebElement text=driver.findElement(By.xpath("//input[@ value='Check availability']"));
		String buttonname=text.getAttribute("value");
		System.out.println(buttonname);
		if(buttonname.equals("Check availability")) {
			System.out.println("pass");
		}
		else {
			System.out.println("fail");
		}
	}
	@Test
	public void logodisplay() {
		boolean status=driver.findElement(By.xpath("//img[@ title='Rediffmail']")).isDisplayed();
		if(status==true) {
			System.out.println("logo displayed");
		}
		else {
			System.out.println("not displayed");
		}
	}
}