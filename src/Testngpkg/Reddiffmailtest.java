package Testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Reddiffmailtest {
	ChromeDriver driver;
	String baseUrl="https://register.rediff.com/register/register.php?FormName=user_details";
	@BeforeTest 
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	
	}

	@Test
    public void verifyLogoDisplayed() 
	{
        WebElement logo = driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/a/img"));
        boolean logodisplay=logo.isDisplayed();
        Assert.assertTrue(logodisplay, "Logo is not displayed");
    }

    @Test
    public void testMaleRadioSelected() 
    {
        WebElement maleRadio = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[1]/input"));
        maleRadio.click();
        Assert.assertTrue(maleRadio.isSelected(), "Male radio button is not selected");
    }

    @Test
    public void testCreateAccountButtonEnabled()
    {
        WebElement createAccountBtn = driver.findElement(By.xpath("//*[@id=\"Register\"]"));
        boolean createbuttonenable=createAccountBtn.isEnabled();
        Assert.assertTrue(createbuttonenable, "Create My Account button is not enabled");
    }


}
	


