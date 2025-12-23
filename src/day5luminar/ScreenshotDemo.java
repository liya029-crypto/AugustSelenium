package day5luminar;


import org.junit.Before;
import java.io.File;
import java.io.IOException;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotDemo {
		ChromeDriver driver;
		@Before
		public void setup()
		{
			driver=new ChromeDriver();
			driver.get("file:///E:/abcd.html");
			
		}
		@Test
		public void screenshot() throws IOException {
			File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(src, new File("./screenshot/fullpage.png"));
			WebElement button=driver.findElement(By.xpath("//input[@ value='submit']"));
			File s=button.getScreenshotAs(OutputType.FILE)	;
			FileHandler.copy(s, new File("./screenshot/buttonscrsht.png"));								
		}

}
