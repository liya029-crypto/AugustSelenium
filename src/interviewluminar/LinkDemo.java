package interviewluminar;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkDemo {
ChromeDriver driver;
@Before
public void setup() {
driver=new ChromeDriver();
driver.get("https://www.orangehrm.com/");
}
@Test
public void countdemo() {
	List<WebElement> links=driver.findElements(By.tagName("a"));
	System.out.println(links.size());
	for(WebElement text:links) {
	String linktext=text.getText();
	System.out.println(linktext);
	String linkname=text.getAttribute("href");
	System.out.println(linkname);
	
}


}
}
