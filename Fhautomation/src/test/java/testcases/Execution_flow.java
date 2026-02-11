package testcases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import basepackage.Baseclass;
import pages.Loginpage;

public class Execution_flow extends Baseclass {

	private static	ThreadLocal<WebDriver > tddriver = new ThreadLocal< >();
	
	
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
	@Test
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
