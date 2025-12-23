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

public class ScreenshotPrac {
	WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://rishiherbalindia.linker.store/health");
		driver.manage().window().maximize();
	}
	@Test
	public void test() throws IOException {
	//TakesScreenshot ts=(TakesScreenshot)driver;
	//File src=ts.getScreenshotAs(OutputType.FILE);
	//FileHandler.copy(src, new File("./screenshot/rish.png"));
	WebElement image=driver.findElement(By.xpath("//*[@id=\"content\"]/div[1]/div[1]/img"));
	File source=image.getScreenshotAs(OutputType.FILE);
	FileHandler.copy(source, new File("./screenshot/rishispecific.png"));
	}

}
