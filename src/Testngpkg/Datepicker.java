package Testngpkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepicker {
	WebDriver driver;

    @BeforeTest
    public void setup()
    {
        driver = new ChromeDriver();
        driver.get("https://demo.automationtesting.in/Datepicker.html");
    }

    @Test
    public void datepicker()
    {
        String expectedMonth = "May 2026";

        driver.findElement(By.id("datepicker1")).click();

        
        while (true) 
        {
            String monthText = driver.findElement(By.xpath("//*[@id='ui-datepicker-div']/div/div")).getText();

            if (monthText.equals(expectedMonth))
            {
                System.out.println("Month found: " + monthText);
                break;
            } 
            else
            {
                driver.findElement(By.xpath("//*[@id='ui-datepicker-div']/div/a[2]")).click();
            }
        }

      
        List<WebElement> dateList = driver.findElements(By.xpath("//*[@id='ui-datepicker-div']/table/tbody/tr/td/a"));

        for (WebElement dateElement : dateList) 
        {
            String date = dateElement.getText();
            if (date.equals("24"))
{
                dateElement.click();
                System.out.println("Date selected: " + date);
                break;
            }
        }
	}
	
}


