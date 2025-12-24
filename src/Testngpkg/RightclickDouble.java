package Testngpkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class RightclickDouble {
	ChromeDriver driver;
	String baseUrl="https://demo.guru99.com/test/simple_context_menu.html";
	@BeforeTest 
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test

	public void clicktest() 

	{

		Actions act=new Actions(driver);

		WebElement btn =driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));	

		act.contextClick(btn);

		act.perform();

		driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]")).click();

		Alert a=driver.switchTo().alert(); 

		a.accept();
		
        WebElement doubleclckbtn=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));

		act.doubleClick(doubleclckbtn);

		act.perform();

		Alert b=driver.switchTo().alert();

		System.out.println(b.getText());

		

	}

	
}


