package Testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Draganddrop {
	ChromeDriver driver;
	String baseUrl="https://demo.guru99.com/test/drag_drop.html";
	@BeforeTest 
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
		driver.manage().window().maximize();
	
	}

	@Test
    public void dragDrop() throws InterruptedException
    {
		Actions act = new Actions(driver);

		
		
				WebElement bank = driver.findElement(By.xpath("//li[@id='credit2']/a"));
				WebElement debitAccount = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
				act.dragAndDrop(bank, debitAccount).perform();

				
				WebElement amount1 = driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
				WebElement debitAmount = driver.findElement(By.xpath("//*[@id=\"amt7\"]/li"));
				act.dragAndDrop(amount1, debitAmount).perform();

				
				WebElement sales = driver.findElement(By.xpath("//*[@id=\"credit1\"]/a"));
				WebElement creditAccount = driver.findElement(By.xpath("//*[@id=\"loan\"]/li"));
				act.dragAndDrop(sales, creditAccount).perform();

				
				WebElement amount2 = driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
				WebElement creditAmount = driver.findElement(By.xpath("//*[@id=\"amt8\"]/li"));
				act.dragAndDrop(amount2, creditAmount).perform();

				
				WebElement message = driver.findElement(By.xpath("//*[@id=\"equal\"]/a"));
				Assert.assertTrue(message.isDisplayed(), "Message not displayed");

				
		
	}

}
