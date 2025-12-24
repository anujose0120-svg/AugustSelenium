package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogocorrectRediff {
	ChromeDriver driver;
	String baseUrl="https://register.rediff.com/register/register.php?FormName=user_details";
	@Before 
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void logoVerification() {

	    
	    WebElement logo = driver.findElement( By.xpath("//img[contains(@src,'rediff')]")
	    );

	   
	    if (logo.isDisplayed())
	    {
	        System.out.println("PASS – Rediffmail logo is displayed");
	    } 
	    else
	    {
	        System.out.println("FAIL – Logo is not displayed");
	    }
	}

}
