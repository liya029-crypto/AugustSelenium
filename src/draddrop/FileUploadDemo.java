package draddrop;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUploadDemo {
	ChromeDriver driver;

	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
	
		driver.get("https://demo.guru99.com/test/upload/");
		driver.manage().window().maximize();
	}
	@Test
	public void test() {
		driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]")).sendKeys("E:\\SQLQueries.txt");
		WebElement checkbox=driver.findElement(By.xpath("//*[@id=\"terms\"]"));
		if (!checkbox.isSelected()) {
            checkbox.click();
        }
		driver.findElement(By.xpath("//*[@id=\"submitbutton\"]")).click();
		
	}

}
