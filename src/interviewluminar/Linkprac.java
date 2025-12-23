package interviewluminar;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;



import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Linkprac {
	ChromeDriver driver;

	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
	
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void test() {
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println(links.size());
		for(WebElement linktext:links) {
			System.out.println(linktext.getText());
			System.out.println(linktext.getAttribute("href"));
			String urlLink=linktext.getAttribute("href");
		urlresponse( urlLink );
		}
	}

	private void urlresponse(String urlLink )  {
		try {
		
		URI ob=new URI(urlLink);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		con.connect();
		if(con.getResponseCode()==200) {
			System.out.println("successfull");
		}
		else if(con.getResponseCode()==404){
			System.out.println("brokenlink");
		}
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}

}
