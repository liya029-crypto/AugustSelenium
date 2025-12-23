package path3;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonCheck {
	ChromeDriver driver;

	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
	}
	@Test
	public void oper() {
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Books",Keys.ENTER);
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		driver.findElement(By.xpath("//div[@id='nav-xshop']/ul/li[6]/div/a")).click();
		driver.findElement(By.xpath("//a[@id='nav-cart']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@id='nav-hamburger-menu']")).click();
	}
	@After
	public void tearDown() {
		driver.quit();
	}
	
		

	

}
