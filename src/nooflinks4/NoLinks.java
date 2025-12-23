package nooflinks4;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NoLinks {
	ChromeDriver driver;

	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.google.com/");
}
	@Test
	public void countno() {
		List<WebElement> count=driver.findElements(By.tagName("a"));
		System.out.println(count.size());
		
		
		for (WebElement link : count) {
            String linkText = link.getText();
            String linkURL = link.getAttribute("href");
            System.out.println("Text: " + linkText );
            System.out.println("link:" + linkURL);
        }
	}
}
