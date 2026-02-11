package testcases;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

import basepackage.Baseclass;
import pages.Loginpage;

public class TC003 extends Baseclass {
	@Test
	public void TC003() throws InterruptedException
	{
		//Test Case 3: Login User with incorrect email and password
		Loginpage lp = new Loginpage(driver, this);
		lp.verifyhomepage().
		clicksignup_login().
		verifysignupbtn().
		verifylogintoacc().
		enteremail("karthik.v@yopmail.com").
		enterpassword("password12").
		clickloginbtn().
		wrong_cred_msg();
	

}
}
