package Testngpkg;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriventest {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		
	}
	@Test
    public void test() throws Exception
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        FileInputStream ob = new FileInputStream("C:\\Users\\LENOVO\\OneDrive\\Desktop\\Book1.xlsx");
        XSSFWorkbook wb = new XSSFWorkbook(ob);
        XSSFSheet sh = wb.getSheet("Sheet1");

        int r = sh.getLastRowNum();

        for (int i = 1; i <= r; i++)
        {
            String email = sh.getRow(i).getCell(0).getStringCellValue();
            String password = sh.getRow(i).getCell(1).getStringCellValue();

            System.out.println("email = " + email);
            System.out.println("password = " + password);

            driver.get("https://www.facebook.com");
            
            driver.findElement(By.name("email")).clear();
            driver.findElement(By.name("email")).sendKeys(email);

            driver.findElement(By.name("pass")).clear();
            driver.findElement(By.name("pass")).sendKeys(password);

            driver.findElement(By.name("login")).click();

            
        }


    }
}
