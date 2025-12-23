package nooflinks4;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkwithResponseCode {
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
         
            String linkURL = link.getAttribute("href");
            verify(linkURL);
        }
	}
	private void verify(String linkURL) {
		try {
			URI ob=new URI(linkURL)	;
			HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
			con.connect();
			if(con.getResponseCode()==200) {
				System.out.println("Succesful"+linkURL);
			}
			else if(con.getResponseCode()==404) {
				System.out.println("Broken link"+linkURL);
			}
		}
			catch(Exception e) {
				System.out.println(e.getMessage());
			}
		}
	}


	




