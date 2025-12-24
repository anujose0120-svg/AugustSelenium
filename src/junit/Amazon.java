package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {
	ChromeDriver driver;
	String baseUrl="http://www.amazon.in";
	@Before 
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void AmazonSearch()
	{
	driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Books", Keys.ENTER);
    driver.findElement(By.xpath("//div[@id='nav-xshop']/ul/li[6]/div/a"));
    driver.findElement(By.xpath("//span[@id='nav-cart-count']")).click();
    driver.navigate().back();
    driver.findElement(By.xpath("//div[@class='nav-left']/a/i")).click();

}
}
