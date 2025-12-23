package interviewluminar;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FilePrac {
	ChromeDriver driver;

	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
	
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		driver.manage().window().maximize();
	}
	@Test
	public void test() throws AWTException {
		driver.findElement(By.xpath("//*[@id='pickfiles']")).click();
		fileupload("\"G:\\Desktop\\25 January.docx\"");
	}
	private void fileupload(String file) throws AWTException {
		StringSelection select=new StringSelection(file);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(select, null);
		Robot robot=new Robot();
		robot.delay(2000);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);
		robot.delay(2000);
		robot.keyPress(KeyEvent.VK_ENTER);
		
		robot.keyRelease(KeyEvent.VK_ENTER);
				
	}

}
