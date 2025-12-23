package interviewluminar;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragdropPrac {
	WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
	
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		driver.manage().window().maximize();
	}
	@Test
	public void test() {
		Actions act=new Actions(driver);
		WebElement amountdebit=driver.findElement(By.xpath("//*[@id=\"bank\"]/li"));
		WebElement bank=driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));
		act.dragAndDrop(bank,amountdebit).build().perform();
		
	}

}
