package interviewluminar;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SantamonicaDemo {
	ChromeDriver driver;
	@BeforeTest
	
	public void setup() {
	driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://santamonicaedu.in/");
	driver.manage().window().maximize();
	}
	@Test
	public void logosetup() throws InterruptedException {
		boolean logo=driver.findElement(By.xpath("//img[@id='logo-img']")).isDisplayed();
		if(logo==true) {
			System.out.println("logo displayed");
		}
		else {
			System.out.println("logo not displayed");
		}
		Thread.sleep(3000);
	}
		@Test
		public void brokenlink() throws URISyntaxException, InterruptedException {
			List<WebElement> link=driver.findElements(By.tagName("a"));
			System.out.println("no of links"+link.size());
	for(WebElement linkname: link) {
	
		String url=linkname.getAttribute("href");
	try {
	URI ob=new URI(url);
	HttpURLConnection connect=(HttpURLConnection)ob.toURL().openConnection();
	connect.connect();
	
	if(connect.getResponseCode()==404) {
		System.out.println("Broken link"+url);
	}
	}
	catch(Exception e) {
		System.out.println(e.getMessage());
	}
		
	}
	driver.findElement(By.xpath("//div[@class='modal-dialog modal-dialog-centered modal-lg']//button[contains(@aria-label,'Close')]")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//li[@id='menu-item-1128']//a[normalize-space(text())='Find A Course']")).click();
	}
}
