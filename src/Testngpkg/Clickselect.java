package Testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Clickselect {
	ChromeDriver driver;
	String baseUrl="https://www.santamonicaedu.in";
	@BeforeTest 
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
		driver.manage().window().maximize();
	}
	
	
	@Test
	 public void clickFindCourse() 
	 {

	        
		 Actions act = new Actions(driver);
		 WebElement findCourse = driver.findElement(By.xpath("//*[@id=\"menu-item-1128\"]/a"));
		 act.moveToElement(findCourse).click().perform();
	    }
	 }


