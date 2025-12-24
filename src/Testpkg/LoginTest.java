package Testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import Basepkg.Baseclass;
import Pagepkg.LoginPage;


public class LoginTest extends Baseclass {
	@Test(priority=3)
	public void logintest()
	{
		
		ob.setValues("abc@gmail.com","abc123");
		ob.login();
	}
	@Test(priority=2)
	public void titleverificationTest()
	{
		String actualtitle=ob.titleVerification();
		Assert.assertEquals(actualtitle,"Facebook","Title mismatch");
	}
	@Test(priority=1)
	public void logoTest()
	{
		boolean logo =ob.Logodisplay();
		Assert.assertTrue(logo,"not displayed");
	}
}
