package interviewluminar;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatadrivenPrac {
	
		WebDriver driver;
		@BeforeTest
		public void setup() {
			driver=new ChromeDriver();
			driver.get("https://the-internet.herokuapp.com/javascript_alerts");
			driver.manage().window().maximize();
		}
@Test
public void test() throws IOException {
	FileInputStream file=new FileInputStream("\"E:\\Book1.xlsx\"");
	XSSFWorkbook wb=new XSSFWorkbook(file);
	XSSFSheet ws=wb.getSheet("Sheet1");
	int row=ws.getLastRowNum();
	for(int i=1;i<=row;i++) {
		String un=ws.getRow(i).getCell(0).getStringCellValue();
		String pwd=ws.getRow(i).getCell(1).getStringCellValue();
		driver.navigate().back();
	}
}
}

