package seleniumpkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Demoscript {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();//to open browser
		driver.get("https://www.facebook.com");//to launch application
		String actualtitle=driver.getTitle();
		String exptitle="Facebook";
		if(actualtitle.equals(exptitle))
		{
		System.out.println("pass");
		}
		else
		{
			System.out.println("fail");	
		}

	}

}
