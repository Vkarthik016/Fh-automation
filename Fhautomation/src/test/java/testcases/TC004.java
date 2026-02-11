package testcases;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

import basepackage.Baseclass;
import pages.Loginpage;

public class TC004 extends Baseclass{
	
	@Test
	public void TC004() throws InterruptedException
	{
		//Test Case 4: Logout User
		Loginpage lp = new Loginpage(driver, this);
		lp.verifyhomepage().
		clicksignup_login().
		verifysignupbtn().
		verifylogintoacc().
		enteremail("karthik.v@yopmail.com").
		enterpassword("password1").
		clickloginbtn().
		verifyloginas().
		click_logout().
		verifysignupbtn();
		

	}


}
