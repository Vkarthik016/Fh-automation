package testcases;

import org.testng.annotations.Test;


import basepackage.Baseclass;
import pages.Loginpage;

public class TC005 extends Baseclass {
	
	
	public void TC005() throws InterruptedException {

//Test Case 5: Register User with existing email
		Loginpage lp = new Loginpage(driver,this);
		lp.verifyhomepage().
		clicksignup_login().
		verifysignupbtn().
		enter_username("karthik").
		enter_email("karthik.v@yopmail.com").
		click_signupbtn().
		emailexist();

}
}
