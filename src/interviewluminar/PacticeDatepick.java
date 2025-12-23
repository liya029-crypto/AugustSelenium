package interviewluminar;

import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PacticeDatepick {
	
		WebDriver driver;
		@BeforeTest
		public void setup() {
			driver=new ChromeDriver();
			driver.get("https://demo.automationtesting.in/Datepicker.html");
			driver.manage().window().maximize();
		}
		@Test
		public void test() {
			driver.findElement(By.id("datepicker1")).click();
			String expmonthyear="May 2026";
			while(true) {
			String actual=driver.findElement(By.xpath("//div[contains(@class,'ui-datepicker-title')]")).getText();
			if(actual.equalsIgnoreCase(expmonthyear)) {
				System.out.println(expmonthyear);
				break;
			}
			else
			{
driver.findElement(By.xpath("//*[contains(@class,'ui-icon ui-icon-circle-triangle-e')]")).click();

			}
		}
			List<WebElement> days=driver.findElements(By.xpath("//*[contains(@class,'ui-datepicker-calendar')]//tr//td//a"));
			for(WebElement date:days) {
				if(date.getText().equals("15")) {
					date.click();
					break;
				}
			}
		}

}
