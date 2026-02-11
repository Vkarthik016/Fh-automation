package pages;

import java.sql.Driver;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import basepackage.Baseclass;

public class Contact_us_page {

	WebDriver driver;
	Baseclass base;

	//Constructor_______________________________________________________________

	public Contact_us_page(WebDriver driver,Baseclass base) {
		this.driver = driver;
		this.base = base;
	}


	By getin_touch = By.xpath("//div[@class='contact-form']//child::h2"); //child xpath
	By name = By.xpath("(//div[@class='form-group col-md-6']//child::input)[1]");
	By email =By.xpath("(//div[@class='form-group col-md-6']//child::input)[2]");
	By subject =By.xpath("(//div[@class='form-group col-md-12']//child::input)[1]");
	By message =By.xpath("//div[@class='form-group col-md-12']//child::textarea");
	By file_upload =By.xpath("//input[@type='file']");
	By submit_btn =By.xpath("//input[@type='submit']");
	By success_msg = By.xpath("//div[@class='status alert alert-success']");
	By home =By.xpath("//span[text()=' Home']");




	public Contact_us_page verify_getintouch()
	{	
		Assert.assertTrue(driver.findElement(getin_touch).isDisplayed(),
				"'get in touch' not displayed");
		return this;

	}
	public Contact_us_page enter_details(String name1, String email1 ,String subject1 ,String message1)
	{
		driver.findElement(name).sendKeys(name1);
		driver.findElement(email).sendKeys(email1);
		driver.findElement(subject).sendKeys(subject1);
		driver.findElement(message).sendKeys(message1);
		return this;
	}
	public Contact_us_page upload_file()
	{
		String filepath=	System.getProperty("user.dir") + "/Files/file-sample_100kB.doc";
		driver.findElement(file_upload).sendKeys(filepath);
		return this;
	}
	public Contact_us_page click_submit()
	{
		driver.findElement(submit_btn).click();
		return this;
	}
	public Contact_us_page clickok_alert()
	{
		Alert al = driver.switchTo().alert();
		al.accept();
		return this;
	}
	public Contact_us_page verify_success_msg()
	{
		Assert.assertTrue(driver.findElement(success_msg).isDisplayed(),
				"no success message displayed");
		return this;	
	}
	public Loginpage click_home()
	{
		driver.findElement(home).click();
		return new Loginpage(driver, base);
	}
}
