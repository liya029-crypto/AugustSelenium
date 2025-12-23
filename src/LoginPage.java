import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver;
	//constructor
	LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	//Locator
	By usernm=By.xpath("//input[@placeholder='Username']");
	By passwrd=By.xpath("//input[@placeholder='Password']");
	By login=By.xpath("//button[@type='submit']");


//Action methods
public void setusername(String user) {
	driver.findElement(usernm).sendKeys(user);
}
public void setpassword(String pwd) {
	driver.findElement(passwrd).sendKeys(pwd);
}
public void clicklogin() {
	driver.findElement(login).click();
}
}


