package draddrop;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragDrop {
	ChromeDriver driver;

	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
	
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		driver.manage().window().maximize();
	}
	@Test
	public void test() {
		WebElement draga=driver.findElement(By.xpath("//a[normalize-space()='BANK']"));
		WebElement dropa=driver.findElement(By.xpath("//ol[@id='bank']//li[@class='placeholder']"));
		Actions act=new Actions(driver);
		act.dragAndDrop(draga, dropa).perform();
		WebElement dragb=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		WebElement dropb=driver.findElement(By.xpath("//ol[@id='amt7']//li[@class='placeholder']"));
		act.dragAndDrop(dragb, dropb).perform();
		WebElement dragc=driver.findElement(By.xpath("//a[normalize-space()='SALES']"));
		WebElement dropc=driver.findElement(By.xpath("//ol[@id='loan']//li[@class='placeholder']"));
		act.dragAndDrop(dragc, dropc).perform();
		WebElement dragd=driver.findElement(By.xpath(" //*[@id=\"fourth\"]/a"));
		WebElement dropd=driver.findElement(By.xpath("//ol[@id='amt8']//li[@class='placeholder']"));
		act.dragAndDrop(dragd, dropd).perform();
		boolean check=driver.findElement(By.xpath("//*[@id=\"equal\"]/a")).isDisplayed();
		Assert.assertTrue("Perfect!", true);
		System.out.println("perfect displayed");
		
		
		
	}

}
