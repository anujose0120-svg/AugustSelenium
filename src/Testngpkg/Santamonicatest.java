package Testngpkg;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.collections.Lists;

@SuppressWarnings("unused")
public class Santamonicatest {
	ChromeDriver driver;
	String baseUrl="https://santamonicaedu.in/";
	@BeforeTest 
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
		driver.manage().window().maximize();
	}
	
	@Test

	public void logoVerification()
	{
		 WebElement logo = driver.findElement(By.xpath("//*[@id=\"logo-img\"]"));

	        Assert.assertTrue(logo.isDisplayed(), "Logo is NOT displayed on the homepage");

	        System.out.println("Logo is displayed successfully");
	}

	
	@SuppressWarnings("deprecation")
	@Test
	public void verifyBrokenLinks() throws IOException 
	{
        List<WebElement> links = driver.findElements(By.tagName("a"));

        System.out.println("Total links: " + links.size());

        for (WebElement link : links)
        {
            String url = link.getAttribute("href");

            if (url == null || url.isEmpty()) 
            {
                System.out.println("URL is empty or null");
                continue;
            }

            try {
                HttpURLConnection connection =
                        (HttpURLConnection) (new URL(url).openConnection());
                connection.setRequestMethod("HEAD");
                connection.connect();

                int responseCode = connection.getResponseCode();

                if (responseCode >= 400) {
                    System.out.println("BROKEN LINK  " + url +" Response Code: " + responseCode);
                } 
                else 
                {
                    System.out.println("VALID LINK  " + url + " Response Code: " + responseCode);
                }
            } catch (Exception e)
            {
                System.out.println("ERROR with URL  " + url);
            }
        }
    }
	@Test
	 public void clickFindCourse() 
	 {

	        
		 Actions act = new Actions(driver);
		 WebElement findCourse = driver.findElement(By.xpath("//*[@id=\"menu-item-1128\"]/a"));
		 act.moveToElement(findCourse).click().perform();
	    }
	 }

    
    
    



   
   