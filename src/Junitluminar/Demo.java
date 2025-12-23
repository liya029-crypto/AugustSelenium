package Junitluminar;


	import org.junit.After;
	import org.junit.Before;
	import org.junit.Test;
	import org.openqa.selenium.chrome.ChromeDriver;
	public class Demo {
	
		ChromeDriver driver;
		@Before
		public void setup()
		{
			driver= new ChromeDriver();
			driver.get("https://www.facebook.com/");
		}
		@Test

			public void testverification() {
			String actualtitle=driver.getTitle();
			String exptitle="facebook";
			if(actualtitle.equals(exptitle)) {
				System.out.println("test pass");
				
			}
			else {
				System.out.println("test fail");
			}
		}
			@Test
			public void content() 
			{
				String actualcontent=driver.getPageSource();
				String expcontent="create";
				if(actualcontent.contains(expcontent)) {
					System.out.println("content is present");
				
			}
				else {
					System.out.println("contentis not present");
				}
		}
	@After
			public  void tearDown()
	{
		driver.quit();
	}
		

	}



