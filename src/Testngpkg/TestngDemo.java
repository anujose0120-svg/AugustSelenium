package Testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestngDemo {
	@BeforeTest 
	public void setup()
	{
		System.out.println("browser open");
	}
	@BeforeMethod
	public void urlloading()
	{
		System.out.println("url");
	}
	@Test(priority=2,groups= {"smoke","regression"})
	public void test1()
	{
		System.out.println("test1");
	}
	@Test(priority=4,groups= {"sanity"})
	public void test2()
	{
		System.out.println("test2");
	}
	@Test(priority=1,groups= {"smoke"})
	public void test3()
	{
		System.out.println("test3");
	}
	@Test(groups= {"sanity"})
	public void test4()
	{
		System.out.println("test4");
	}
	@AfterMethod
	public void aftermethod()
	{
		System.out.println("aftermethod");
	}
	@AfterTest
	public void tearDown()
	{
		System.out.println("browser close");
	}
	

}
