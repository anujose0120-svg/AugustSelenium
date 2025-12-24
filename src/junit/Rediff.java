package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rediff {
	ChromeDriver driver;
	String baseUrl="http://www.rediffmail.com";
	@Before 
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void Rediffmail()
	{
	
    driver.findElement(By.xpath("//*[contains@name,'name'](1)"));
    driver.findElement(By.xpath("//*[contains@name,'login']"));
    driver.findElement(By.xpath("//*[contains@name,'password')and@placeholder='Enter password'][1]"));

}
}
