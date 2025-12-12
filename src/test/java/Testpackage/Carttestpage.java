package Testpackage;

import java.io.IOException;

import org.testng.annotations.Test;

import Basepackage.Baseclass;

public class Carttestpage extends Baseclass {
	
	
	@Test(priority=1)
	public void formtest()
	{
		obj.login("standard_user","secret_sauce");
		homeobj.add_to_cart();
		homeobj.check_out();
		cartobj.form("Abc", "Xyx", "123");
	}
	
	@Test(priority=2)
	public void screenshottest() throws IOException
	{
		cartobj.screenshot();
	} 
}





















