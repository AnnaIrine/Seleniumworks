package Pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class Homepage {
	WebDriver driver;
	@FindBy(xpath = "//*[@id=\"header_container\"]/div[2]/div/span/select ")WebElement dropdown;
	@FindBy (xpath = "//*[@id=\"header_container\"]/div[2]/div/span/select/option[3] ")WebElement price;
	@FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-backpack\"]")WebElement addtocart;
	@FindBy(xpath="//*[@class=\"shopping_cart_container\"]")WebElement carticon;
	@FindBy(xpath ="//*[@id=\"checkout\"]")WebElement checkout;
	
    public Homepage(WebDriver driver) {
    	this.driver = driver;
    	PageFactory.initElements(driver, this);
    	
    }
    
    @Test(priority=1)
    public void drop_down() {
		dropdown.click();
	    price.click(); // To click the dropdown button 
		
	}	
    @Test(priority=2)
   public void add_to_cart() {
    addtocart.click();// add to cart
    carticon.click();
   }
    
	@Test(priority=3)
    public void cart_icon() {
    	carticon.click(); // to click cart icon 
    }
    
	@Test(priority=4)
    public void check_out() {
    	checkout.click(); // to click checkout 
    }
	
	
    @Test
    public String title() {
    	return driver.getTitle();
    }
    
    
}
 














//public void dropdown() {
	//dropdown.click();
	//price.click(); // To click the dropdown button 
//}
//homepage title verification
	//drop down handling by using the select class page factory use cheyth locate cheyanm 
	// add to cart button use cheyth 
	// cart icon click cheyanm 
	// 3 methood 
	//title verifecation 
	//dropdown handling
	//add to cart 
	