package junit;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.base.VerifyException;

public class Linkresponsecode {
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
	           

}
	}
		 private void verify(String link)
		 {
			 try
			 {
			 URI ob=new URI (link);
				HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
				con.connect();
				if(con.getResponseCode()==404)
				{
					System.out.println("successful:response code=200"+link);
				}
		 }catch (Exception e) 
		 {
			 System.out.println(e.getMessage());
		 }
	}
}

	

