package interviewluminar;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DifferentDropdown {
	WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
	}
	@Test
	public void test() {
		driver.findElement(By.id("datepicker1")).click();
		while(true) {
		String expected ="January 2026";
		
		WebElement actualmonthyear=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div"));
		if(actualmonthyear.getText().equals(expected)) {
			System.out.println(actualmonthyear);
		break;
		}
		else {
			driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span")).click();
			
		}}
		
List<WebElement> date=driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
String actualdate="12";
for (WebElement pickdate: date) {
	if(pickdate.getText().equals(actualdate)) {
		pickdate.click();
		break;
	}
	
}
	}

}
