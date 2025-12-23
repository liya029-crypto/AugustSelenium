package testngmouseactions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RightclickLuminar {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	}
	@Test
	public void righttest() throws InterruptedException {
		WebElement rgt=driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
		Actions act=new Actions(driver);
		act.contextClick(rgt).perform();
		driver.findElement(By.xpath("//span[normalize-space()='Edit']")).click();
		Alert myalert=driver.switchTo().alert();
		System.out.println(myalert.getText());
		myalert.accept();
		WebElement db=driver.findElement(By.xpath("//button[normalize-space()='Double-Click Me To See Alert']"));
		Thread.sleep(5000);
		act.doubleClick(db).perform();
		System.out.println(myalert.getText());
		myalert.accept();
		
	}

}
