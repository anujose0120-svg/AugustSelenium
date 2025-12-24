package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {
	ChromeDriver driver;
	String baseUrl="https://register.rediff.com/register/register.php?FormName=user_details";
	@Before 
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void DropdownValue()
	{
		 // Locate the dropdowns
        WebElement dayDropdown = driver.findElement(By.xpath("//select[contains(@name,'DOB_Day')]"));
        WebElement monthDropdown = driver.findElement(By.xpath("//select[contains(@name,'DOB_Month')]"));
        WebElement yearDropdown = driver.findElement(By.xpath("//select[contains(@name,'DOB_Year')]"));

        // Create Select objects
        Select selectDay = new Select(dayDropdown);
        Select selectMonth = new Select(monthDropdown);
        Select selectYear = new Select(yearDropdown);

        // Select values
        selectDay.selectByVisibleText("15");     // Select day
        selectMonth.selectByVisibleText("MAR");  // Select month
        selectYear.selectByVisibleText("2000");  // Select year

        
    }
	}
	


