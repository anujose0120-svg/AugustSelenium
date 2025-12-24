package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitDemo {
	ChromeDriver driver;
	String baseUrl="http://www.facebook.com";
	@Before 
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void  titleVerification()
	{
		String actualtitle=driver.getTitle();
		String exptitle="Facebook";
		if(actualtitle.equals(exptitle))
		{
		System.out.println("pass");
		}
		else
		{
			System.out.println("fail");	
		}
	}
	
	@Test
	public void contentVerification()
	{
		String src=driver.getPageSource();
		String expcontent="create";
		if(src.contains(expcontent))
		{
			System.out.println("content is present");
		}
		else
		{
			System.out.println("not present");
		}
	}
	
	@After
	public void tearDown()
	{
		driver.quit();
	}
	

}
