package interviewluminar;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class OpenAmazon {
	WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
	
		driver.manage().window().maximize();
	}
	@Test
	public void test() {
		
		WebElement phone=driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]"));
		phone.sendKeys("phone");
		driver.findElement(By.xpath("//*[@id=\"nav-search-bar-form\"]/div[3]/div")).click();
		driver.findElement(By.xpath("(//*[contains(@class,'a-size-medium a-spacing-none a-color-base a-text-normal')])[1]")).click();
		Set<String> WindowId=driver.getWindowHandles();
		
		List<String> windowList=new ArrayList(WindowId);
		driver.switchTo().window(windowList.get(1));
		driver.findElement(By.xpath("(//input[@id='add-to-cart-button'])[2]")).click();
		
	}

}
