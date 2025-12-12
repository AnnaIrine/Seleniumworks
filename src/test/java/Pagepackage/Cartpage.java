package Pagepackage;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cartpage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"first-name\"]")WebElement firstname;
	@FindBy(xpath="//*[@id=\"last-name\"]")WebElement lastname;
	@FindBy(xpath="//*[@id=\"postal-code\"]")WebElement postcode;
	@FindBy(xpath="//*[@id=\"continue\"] ")WebElement cont;
	@FindBy(xpath="//*[@id=\"finish\"] ")WebElement finish;
	
	public Cartpage(WebDriver driver) {
		this.driver = driver;
    	PageFactory.initElements(driver, this);
		
	}
	
	public void form(String fname, String lname,String code)
	{
		
		firstname.sendKeys(fname);
		lastname.sendKeys(lname);
		postcode.sendKeys(code);
		cont.click();
		finish.click();
	}
	
	public void screenshot() throws IOException{
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s,new File("C:\\Users\\hp\\Desktop\\selenium works\\Screenshot\\thankyou.png"));
		System.out.println("Sucessfully saved");
	}
	
}




//TODO Auto-generated method stub
		//locate and click checkout button 
		// form submission and click on continue button 
		// locate and click on finish button 
		// create a method for screenshot
		