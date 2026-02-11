package testcases;

import org.testng.annotations.Test;

import basepackage.Baseclass;
import pages.Loginpage;

public class TC002 extends Baseclass{
	@Test
	public void TC002() throws InterruptedException
	{
		//Test Case 2: Login User with correct email and password
		Loginpage lp = new Loginpage(driver, this);
		lp.verifyhomepage().
		clicksignup_login().
		verifysignupbtn().
		verifylogintoacc().
		enteremail("karthik.v@yopmail.com").
		enterpassword("password1").
		clickloginbtn().
		verifyloginas();
//		deletebtn().
//		verifyacc_deleted().
//		click_cont();
	}
	
	

}
