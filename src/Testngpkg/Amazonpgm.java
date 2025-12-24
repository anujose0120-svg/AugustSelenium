package Testngpkg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Amazonpgm {
	 WebDriver driver;

	    @BeforeTest
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	    }

	    @Test
	    public void addToCartTest()
	    {
	         
	       
	        driver.get("https://www.amazon.in/");
	        driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]")).sendKeys("phone", Keys.ENTER);
	        driver.findElement(By.xpath("(//div[contains(@data-component-type,'search-result')])[1]//a")).click();
	        
	        String parent = driver.getWindowHandle();
	        Set<String> tabs = driver.getWindowHandles();

	        for (String handle : tabs) {

	            if (!handle.equals(parent)) {


	                driver.switchTo().window(handle);
	            }

	                driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div[5]/div[1]/div[4]/div/div[1]/div/div[1]/div/div/div[2]/div/div[2]/div/form/div/div/div[39]/div[1]/span/span/span/input")).click();

	               
	            }
	        }
	        
	      
	    }

	        
	    
	


