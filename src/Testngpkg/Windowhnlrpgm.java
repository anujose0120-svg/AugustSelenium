package Testngpkg;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Windowhnlrpgm {
	WebDriver driver;

    @BeforeTest
    public void beforeTest() {

        driver = new ChromeDriver();
        driver.get("http://www.facebook.com");

    }

    @Test
    public void test() 
    {

        System.out.println(driver.getTitle());

        driver.switchTo().newWindow(WindowType.TAB);

        driver.get("https://www.ebay.com");

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.google.com");

        ArrayList<String> li = new ArrayList<>(driver.getWindowHandles());

        driver.switchTo().window(li.get(0));
    }
}


