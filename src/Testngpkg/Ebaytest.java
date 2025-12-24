package Testngpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Ebaytest {
	ChromeDriver driver;
	String baseUrl="https://www.ebay.com/";
	@BeforeTest 
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	
	}

@Test
public void placeElement() 
{
	
      WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));//-explicit wait
     //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); -implicit wait 
	 Actions act = new Actions(driver);
	 WebElement Electronics = driver.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]/a"));
	 act.moveToElement(Electronics).perform();
	 //explicit wait
	 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a"))).click();
	// driver.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a"));
   }
}

