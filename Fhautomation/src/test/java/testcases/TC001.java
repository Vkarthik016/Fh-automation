package testcases;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

import basepackage.Baseclass;
import pages.Loginpage;

public class TC001 extends Baseclass{
	@Test
	public void TC001() throws InterruptedException {

//Test Case 1: Register User
		Loginpage lp = new Loginpage(driver,this);
		lp.verifyhomepage().
		clicksignup_login().
		verifysignupbtn().
		enter_username("karthik").
		enter_email("karthik.v@yopmail.com").
		click_signupbtn().
		verifyaccount_info().
		title().
		enter_password("password1").
		enterday("16").
		entermonth("November").
		enteryear("1996").
		newslettercheckbox().
		offerscheckbox().
		fill_personalinfo("karthik", "VK","foodhub", "xyz", 
		"abc", "India","TN","Chennai","641008","7871673221").
		clickcreate_acc().
		acc_created().
		clickcontinue().
		verifyloginas();
		//deletebtn().
		//verifyacc_deleted().
		//click_cont();

	}

}
