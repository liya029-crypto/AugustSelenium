package testngpack6;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationDemo {
	@BeforeTest
	public void setup() {
		System.out.println("open browser");
	}
	@BeforeMethod
	public void urlloading() {
		System.out.println("open url");
	}
	@Test(priority=2, dependsOnMethods = {"test2"})
	public void test1() {
		System.out.println("Test1");
	}
	@Test(priority=1)
	public void test2() {
		System.out.println("test2");
	}
	@Test(enabled=false)
	public void test3() {
		System.out.println("test3");
	}
	@Test
	public void test4() {
		System.out.println("test 4");
	}
	
	@AfterMethod
	public void aftermthd() {
		System.out.println("report");
	}
	@AfterTest
	public void teardown() {
		System.out.println("finish");
	}

}
