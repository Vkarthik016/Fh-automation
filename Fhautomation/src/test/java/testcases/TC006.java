package testcases;

import org.testng.annotations.Test;

import basepackage.Baseclass;
import pages.Contact_us_page;
import pages.Loginpage;

public class TC006 extends Baseclass{
	@Test
	public void TC006() throws InterruptedException
	{
		Loginpage lp = new Loginpage(driver,this);
		lp.verifyhomepage().
		clickcontact_us().
		verify_getintouch().
		enter_details("karthik" ,"karthik.v@yopmail.com","test message","test test").
		upload_file().
		click_submit().
		clickok_alert().
		click_home().
		verifyhomepage();
		
	
	
	
	}

}
