package Testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Facebook {
	  ChromeDriver driver;

	    @BeforeTest
	    public void openBrowser() {
	        driver = new ChromeDriver();
	        driver.get("https://www.facebook.com");
	      
	    }
	    @Parameters({"username","pswd"})

	    @Test
	    public void login() {
	        driver.findElement(By.id("email")).sendKeys("username");
	        driver.findElement(By.id("pass")).sendKeys("pswd");
	        driver.findElement(By.name("login")).click();
	        
	    }

	    
	
}

