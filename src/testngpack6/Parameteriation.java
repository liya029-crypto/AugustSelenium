package testngpack6;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameteriation {
	@Parameters({"a"})
	@Test
	public void test(String v) {
		
		System.out.println(v);
	}
	

}
