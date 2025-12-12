package Basepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import Pagepackage.Cartpage;
import Pagepackage.Homepage;
import Pagepackage.Swagloginpage;

public class Baseclass {
	public static WebDriver driver;
	public Swagloginpage obj;
	public Homepage homeobj;
	public Cartpage cartobj;
	
	@BeforeClass
	public void setup() {
		
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--incognito");
	
		driver = new ChromeDriver(options);
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	 
	@BeforeMethod 
	public void objectmethod() {
		obj = new Swagloginpage(driver); // can be used in every in the test class (
	    homeobj = new Homepage(driver);
	    cartobj = new Cartpage(driver);
	
	
	}
}
