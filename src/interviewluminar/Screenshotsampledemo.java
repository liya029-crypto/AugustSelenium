package interviewluminar;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Screenshotsampledemo {
	WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
	}
	@Test
	public void testscreenshot() throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		
FileHandler.copy(source, new File("./screenshot/oran.png"));
WebElement specific=driver.findElement(By.xpath("//*[contains(@class,'oxd-button oxd-button--medium oxd-button--main orangehrm-login-button')]"));
File sp=specific.getScreenshotAs(OutputType.FILE);
FileHandler.copy(sp, new File("./screenshot/orangipecific.png"));

	}

}
