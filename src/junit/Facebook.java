package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {
	ChromeDriver driver;
	String baseUrl="http://www.facebook.com";
	@Before 
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void login()
	{
		WebElement email=driver.findElement(By.id("email"));
		email.sendKeys("abc@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("abc123");
		driver.findElement(By.name("login")).click();
	}

}
