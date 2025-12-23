package testpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import pagepkg.FbLoginPage;

public class BaseClass {
	public static WebDriver driver;
	public static FbLoginPage login;
	@BeforeClass
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	@BeforeMethod
	public void bfrmtd() {
	 login=new FbLoginPage(driver);
	}
	

}
