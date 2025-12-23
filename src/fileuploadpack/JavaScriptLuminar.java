package fileuploadpack;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class JavaScriptLuminar {
	ChromeDriver driver;

	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
	
		driver.get("https://rishiherbalindia.linker.store/");
		driver.manage().window().maximize();
	}
	@Test
	public void test() {
		JavascriptExecutor js=(JavascriptExecutor) driver;
		WebElement button=driver.findElement(By.xpath("//*[contains(text(),'Terms and Conditions')]"));
		js.executeScript("arguments[0].click()", button);

	}

}
