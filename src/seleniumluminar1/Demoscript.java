package seleniumluminar1;

import org.openqa.selenium.chrome.ChromeDriver;

public class Demoscript {

	public static void main(String[] args) {
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
String actualtitle=driver.getTitle();
String expectedtitle="Facebook – log in or sign up";
System.out.println(actualtitle);
if(actualtitle.equals(expectedtitle)) {
	System.out.println("pass");

}
else {
	System.out.println("fail");
}
	}

}
