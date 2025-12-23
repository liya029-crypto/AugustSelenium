package nooflinks4;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResponseCodeDemo {
	ChromeDriver driver;
	String url="https://www.facebook.com/";
	@Test
	public void responsetest() throws URISyntaxException, MalformedURLException, IOException {
	URI ob=new URI(url)	;
	HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
	con.connect();
	int code=con.getResponseCode();
	System.out.println(code);
	}

}

