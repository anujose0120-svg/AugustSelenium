package Testngpkg;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Assertion {
	ChromeDriver driver;
	String baseUrl="https://www.ebay.com/";
	@BeforeTest 
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	
	}

@Test
public void title()
{
	String actualtitle=driver.getTitle();
	String expectedtitle="Ebay";
	Assert.assertEquals(actualtitle, expectedtitle, "title mismatched");
}

}
