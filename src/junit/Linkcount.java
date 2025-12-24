package junit;

import java.util.LinkedHashSet;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linkcount {
	ChromeDriver driver;
	String baseUrl="http://www.google.com";
	@Before 
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void linkCount()
	{
		List<WebElement> li=driver.findElements(By.tagName("a"));
		System.out.println("Total number of links="+li.size());
		 for (WebElement link : li)
		 {
	            String text = link.getText();
	            String href = link.getAttribute("href");

	            System.out.println("Link Text: " + text);
	            System.out.println("Link URL: " + href);
	        }
	}

}
