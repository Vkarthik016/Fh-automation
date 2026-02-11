package basepackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Baseclass {
    protected WebDriver driver;
    protected WebDriverWait wait;

	@BeforeMethod
	public void base()
	{	        
		driver = new ChromeDriver();
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		 wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		 
	}
	
	 public void closeAdIfPresent() {
	        try {
	            By adCloseButton = By.xpath("//div[@id='dismiss-button']");
	            wait.until(ExpectedConditions.elementToBeClickable(adCloseButton)).click();
	            System.out.println("Ad closed successfully");
	        } catch (Exception e) {
	            System.out.println("No ad appeared");
	        }
	    }
	@AfterMethod
	public void teardown()
	{
		//driver.quit();
	}





}
