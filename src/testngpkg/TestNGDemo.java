package testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGDemo {
	@BeforeTest
	public void setUP() {
		System.out.println("Browser Opening");
	}
	@BeforeMethod
	public void urlLoading() {
		System.out.println("Open URL");
	}
	@Test (priority=3, invocationCount=3,groups = "sanity")
	public void test1() {
		System.out.println("Test 1");
	}
	@Test (priority=4, enabled =true,groups = "regression")
	public void test2() {
		System.out.println("Test 2");
	}
	@Test (priority=1,groups = "smoke")
	public void test3() {
		System.out.println("Test 3");
	}
	@Test (priority=2, dependsOnMethods="test2")
	public void test4() {
		System.out.println("Test 4");
	}
	@Test(groups = {"smoke","sanity"})
	public void test5() {
		System.out.println("Test 5");
	}
	@AfterMethod
	public void result() {
		System.out.println("Test result");
	}
	@AfterTest
	public void tearDown() {
		System.out.println("Close");
	}



}
