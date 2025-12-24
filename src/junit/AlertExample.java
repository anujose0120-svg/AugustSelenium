package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertExample {
	ChromeDriver driver;
	String baseUrl="file:///C:/Users/LENOVO/OneDrive/Desktop/selenium/alertexample1.html";
	@Before 
	public void setUp()
	{
		driver=new ChromeDriver();//open browser
		driver.get(baseUrl);
	}

	    @Test
	    public void testAlertExamplePage() 
	    {
	    	driver.findElement(By.xpath("/html/body/input[1]")).click();
	    	Alert a=driver.switchTo().alert();
	    	System.out.println(a.getText());
	    	a.accept();
	    	//a.dismiss();//to cancel the alert
	    	driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("anu");
	    	driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("anu123");
	    	driver.findElement(By.xpath("/html/body/input[4]")).click();
	    }


}
