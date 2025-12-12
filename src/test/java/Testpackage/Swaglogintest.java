package Testpackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Basepackage.Baseclass;
import Pagepackage.Swagloginpage;

public class Swaglogintest extends Baseclass {
	// WebDriver driver;
	
	@Test(priority=1)
	public void test() {
		
		obj.login( "standard_user", "secret_sauce");
	}
	
	@Test(priority=2)
	public void test2() {
		 String expurl ="https://www.saucedemo.com/";
		 
		 String actualurl = obj.urlvalidation();
		 if(expurl.equals(actualurl))
		 {
			 System.out.println("login Sucessfull");
		 }
		 
	}
	
	

}
