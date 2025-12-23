package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbLoginPage {
	WebDriver driver;
	@FindBy(name="email")
	WebElement fbemail;
	@FindBy(name="pass")
	WebElement fbpwd;
	@FindBy(name="login")
	WebElement fblogin;
	@FindBy(xpath="//*[contains(@class,'fb_logo _8ilh img')]")
	WebElement fbdisplay;
	
	public FbLoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void setValues(String email,String pswd) {
		fbemail.sendKeys(email);
		fbpwd.sendKeys(pswd);
	}
	public void loginClick() {
		fblogin.click();
	}
	public  String titleVerify() {
		return driver.getTitle();
	}
	
	
	

}
