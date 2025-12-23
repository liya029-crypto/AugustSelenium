package testngpack6;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class FacebookDemo {
ChromeDriver driver;
@BeforeTest
public void setup() {
	driver=new ChromeDriver();
	driver.get("https://en-gb.facebook.com/");
}
@Parameters({"Email","password"})
@Test
public void loginface(String un,String pwd) {
	driver.findElement(By.xpath("//input[@id='email']")).sendKeys(un);
	driver.findElement(By.xpath("//input[@id='pass']")).sendKeys(pwd);
	driver.findElement(By.xpath("//button[@name='login']")).click();
}


}
