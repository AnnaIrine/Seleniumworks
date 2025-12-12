package Testpackage;

import org.testng.annotations.Test;

import Basepackage.Baseclass;

public class Homepagetest extends Baseclass {
	
@Test(priority=1)
	public void dropdowntest1() {
		obj.login("standard_user","secret_sauce");
		homeobj.drop_down();
}
	
	@Test(priority=2)
	public void validation()
	{
		String exp="Swaglab";
		String act=homeobj.title();
		if(exp.equals(act))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
	}
	
	@Test (priority=3)
	public void dropdowntest() {
		homeobj.drop_down();
		
	}
	
	@Test (priority=4)
	public void addtocarttest() {
		homeobj.add_to_cart();
	}
	
	@Test (priority=5)
	public void icontest() {
		homeobj.cart_icon();
	}
	
	
	@Test (priority=6)
	public void checkout() {
		homeobj.check_out();
	}
	
	
	
	

}



















































//@test method1 - title verification cheyan olla code kodukanm 
	//@test method2 priority = 2 - method for drop down handling
	// @test method 3 priority =3 - method for add to cart 