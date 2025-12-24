package Testngpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Fileupload {
	ChromeDriver driver;
	String baseUrl="https://demo.guru99.com/test/upload/";
	@BeforeTest 
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       
    }

    @Test
    public void fileUploadTest()
    {
        String filePath = "C:\\Users\\LENOVO\\Downloads";

        driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]")).sendKeys(filePath);
        driver.findElement(By.xpath("//*[@id=\"submitbutton\"]")).click();

        String text = driver.findElement(By.tagName("h3")).getText();
        System.out.println("Result" + text);

    }
}

   
	


