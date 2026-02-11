package pages;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import basepackage.Baseclass;




public class Loginpage{

	WebDriver driver;
	Baseclass base;
	//Constructor_______________________________________________________________

	public Loginpage(WebDriver driver,Baseclass base) {
		this.driver = driver;
		this.base = base;
	}

	//locators ______________________________________________________________

	String URL ="https://automationexercise.com/";
	By signup_login = By.xpath("//a[text()=' Signup / Login']");
	By new_user_signup_btn= By.xpath("//h2[text()='New User Signup!']");
	By logintoacc = By.xpath("//h2[text()='Login to your account']");
	By name = By.name("name");
	By email1= By.xpath("(//input[@name='email'])[1]");
	By password1 = By.name("password");
	By loginbtn= By.xpath("//button[text()='Login']");
	By email = By.xpath(("(//input[@placeholder='Email Address'])[2]"));
	By signupbtn = By.xpath("//button[text()='Signup']");
	By enter_ac_info = By.xpath("//b[text()='Enter Account Information']");
	By gender = By.id("id_gender1");
	By password = By.id("password");
	By date = By.id("days");
	By month = By.id("months");
	By year = By.id("years");
	By newsletter = By.name("newsletter");
	By offers_check = By.name("optin");
	By first_name = By.id("first_name");
	By Last_name = By.id("last_name");
	By company = By.id("company");
	By address1 = By.id("address1");
	By address2 = By.id("address2");
	By country = By.id("country");
	By state = By.id("state");
	By city = By.id("city");
	By zip = By.id("zipcode");
	By mobile_number = By.id("mobile_number");
	By create_acc = By.xpath("//button[text()='Create Account']");
	By acc_created = By.xpath("//b[text()='Account Created!']");
	By continue_btn = By.xpath("//a[text()='Continue']");
	By loggedin_as =By.xpath("//a[text()=' Logged in as ']");
	By deleteacc_btn = By.xpath("//a[text()=' Delete Account']");
	By accnt_deleted = By.xpath("//b[text()='Account Deleted!']");
	By continue1= By.xpath("//a[text()='Continue']");
	By wrongcred_msg = By.xpath("//p[text()='Your email or password is incorrect!']");
	By logout_btn =By.xpath("//a[text()=' Logout']");
	By email_exist =By.xpath("//p[text()='Email Address already exist!']");
	By contact_us= By.xpath("//a[text()=' Contact us']");

	//Actions___________________________________________________________________

	public Loginpage verifyhomepage() throws InterruptedException
	{
		new WebDriverWait(driver, Duration.ofSeconds(10))
		.until(ExpectedConditions.titleContains("Automation"));
		Assert.assertEquals(driver.getCurrentUrl(), URL);
		return this;
	}

	public Loginpage clicksignup_login()
	{
		driver.findElement(signup_login).click();
		return this;

	}
	public Loginpage verifylogintoacc()
	{
		String text ="Login to your account";
		String loginto_acc=	driver.findElement(logintoacc).getText();
		Assert.assertEquals(loginto_acc.toLowerCase() ,text.toLowerCase());
		return this;
	}
	public Loginpage verifysignupbtn()
	{
		String signup_btn = driver.findElement(new_user_signup_btn).getText();
		System.out.println(signup_btn);
		Assert.assertEquals("New User Signup!", signup_btn);
		return this;
	}
	public Loginpage enter_username(String name_1)
	{
		driver.findElement(name).sendKeys(name_1);
		return this;

	}
	public Loginpage enter_email(String email1)
	{
		driver.findElement(email).sendKeys(email1);
		return this;

	}
	public Loginpage click_signupbtn()
	{
		driver.findElement(signupbtn).click();
		return this;
	}
	public Loginpage verifyaccount_info()
	{
		String acc ="Enter Account Information";
		String account_info=driver.findElement(enter_ac_info).getText();
		Assert.assertEquals (acc.toLowerCase(), account_info.toLowerCase());		
		return this;
	}
	public Loginpage title()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500)");
		driver.findElement(gender).click();
		return this;
	}
	public Loginpage enter_password(String password_1)
	{
		driver.findElement(password).sendKeys(password_1);
		return this;
	}
	public Loginpage enterday(String date1)
	{
		Select s= new Select(driver.findElement(date));
		s.selectByVisibleText(date1);
		return this;
	}
	public Loginpage entermonth(String month1)
	{
		Select s = new Select(driver.findElement(month));
		s.selectByVisibleText(month1);
		return this;
	}
	public Loginpage enteryear(String year1)
	{
		Select s=  new Select(	driver.findElement(year));
		s.selectByVisibleText(year1);
		return this;
	}
	public Loginpage newslettercheckbox()
	{
		driver.findElement(newsletter).click();
		return this;
	}
	public Loginpage offerscheckbox()
	{
		driver.findElement(offers_check).click();
		return this;
	}
	public Loginpage fill_personalinfo(String f_name, String L_name, String comp ,String add1 , String add2,
			String country1, String state1,String city1,String zip1, String mob1 )
	{
		driver.findElement(first_name).sendKeys(f_name);
		driver.findElement(Last_name).sendKeys(L_name);
		driver.findElement(company).sendKeys(comp);
		driver.findElement(address1).sendKeys(add1);
		driver.findElement(address2).sendKeys(add2);
		Select s = new Select (driver.findElement(country));
		s.selectByVisibleText(country1);
		driver.findElement(state).sendKeys(state1);
		driver.findElement(city).sendKeys(city1);
		driver.findElement(zip).sendKeys(zip1);
		driver.findElement(mobile_number).sendKeys(mob1);
		return this;
	}
	public Loginpage clickcreate_acc()
	{
		driver.findElement(create_acc).click();
		return this;
	}
	public Loginpage acc_created()
	{
		String acc_created1 = "Account Created!";
		String acc_created2=driver.findElement(acc_created).getText();
		Assert.assertEquals(acc_created1.toLowerCase(), acc_created2.toLowerCase());
		return this;
	}
	public Loginpage clickcontinue()
	{

		driver.findElement(continue_btn).click();
		return this;
	}
	public Loginpage verifyloginas()
	{
		base.closeAdIfPresent();
		String text=	driver.findElement(loggedin_as).getText();
		System.out.println(text);
		Assert.assertTrue(text.startsWith("Logged in as"));
		return this;
	}
	public Loginpage deletebtn()
	{
		base.closeAdIfPresent();
		driver.findElement(deleteacc_btn).click();
		return this;
	}
	public Loginpage verifyacc_deleted()
	{
		base.closeAdIfPresent();
		String text=	driver.findElement(accnt_deleted).getText();
		String text1 = "Account Deleted!";
		System.out.println(text);
		Assert.assertEquals(text1.toLowerCase(), text.toLowerCase());
		return this;
	}
	public Loginpage click_cont()
	{
		driver.findElement(continue1).click();
		return this;
	}
	public Loginpage enteremail(String email)
	{
		driver.findElement(email1).sendKeys(email);
		return this;
	}
	public Loginpage enterpassword(String pw)
	{
		driver.findElement(password1).sendKeys(pw);
		return this;
	}
	public Loginpage clickloginbtn()
	{
		driver.findElement(loginbtn).click();
		return this;
	}
	public Loginpage wrong_cred_msg()
	{
		WebElement wrong_cred_msg =driver.findElement(wrongcred_msg);
		String text=	wrong_cred_msg.getText();
		System.out.println(text);
		Assert.assertTrue(wrong_cred_msg.isDisplayed());
		return this;
	}
	public Loginpage click_logout()
	{
		driver.findElement(logout_btn).click();
		return this;
	}
	public void emailexist()
	{
		WebElement email_exisit=	driver.findElement(email_exist);
		String text = email_exisit.getText();
		System.out.println(text);
		Assert.assertTrue(text.startsWith("Email Address already"));

	}
	public Contact_us_page clickcontact_us()
	{
		driver.findElement(contact_us).click();
		return new  Contact_us_page(driver, base);
	}

}
