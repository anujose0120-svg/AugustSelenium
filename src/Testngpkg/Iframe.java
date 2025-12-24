package Testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Iframe {
	WebDriver driver;

    @BeforeTest
    public void setUp() 
    {
        driver = new ChromeDriver();
        driver.get("https://vinothqaacademy.com/iframe/");
    }

    @Test
    public void test() 
    {
        driver.switchTo().frame("employeetable");
        driver.findElement(By.xpath("//*[@id=\"nameInput\"]")).sendKeys("abc");
    }
}


