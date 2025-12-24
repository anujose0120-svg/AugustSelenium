package junit;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rediffcheckavailabilitytxt {
	ChromeDriver driver;
	String baseUrl="https://register.rediff.com/register/register.php?FormName=user_details";
	@Before 
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void CheckAvailabilitybuttonTxt()
	{
		 WebElement button = driver.findElement(By.xpath("//input[contains(@name,'btnchkavail')]"));

	        String buttonText = button.getAttribute("value");

	        if (buttonText.equals("Check availability")) 
	        {
	            System.out.println("PASS");
	        } 
	        else 
	        {
	            System.out.println("FAIL — Actual text " + buttonText);
    }
		
	}
}


