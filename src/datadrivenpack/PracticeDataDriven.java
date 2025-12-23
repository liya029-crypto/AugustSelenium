package datadrivenpack;

import java.io.FileInputStream;
import java.io.IOException;


import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PracticeDataDriven {
	WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	@Test
	public void test() throws IOException {
		FileInputStream f=new FileInputStream("E:\\Book1.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(f);
		XSSFSheet ws=wb.getSheet("Sheet1");
		int row=ws.getLastRowNum();
		for(int i=1;i<=row;i++) {
			String un=ws.getRow(i).getCell(0).getStringCellValue();
			String pwd=ws.getRow(i).getCell(1).getStringCellValue();
			System.out.println(un);
			System.out.println(pwd);
			WebElement user=driver.findElement(By.xpath("//*[@id=\"email\"]"));
			user.clear();
			user.sendKeys(un);
			driver.findElement(By.xpath("//*[@id=\"pass\"]")).clear();
			driver.findElement(By.xpath("//*[@id=\"pass\"]")).sendKeys(pwd);
			driver.findElement(By.xpath("//button[@name='login']")).click();
			driver.navigate().back();
		}
			
			
			
		
	}

}

