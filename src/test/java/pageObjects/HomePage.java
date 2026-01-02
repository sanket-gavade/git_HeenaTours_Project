package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
	}

	// Verify Logo
	@FindBy(xpath="(//img[@src='https://www.heenatours.in/images/hena-logo.png'])[2]")
	WebElement logo;
	public void verifyLogo() 
	{
		boolean result = logo.isDisplayed();
		if(result == true) {
			System.out.println("Logo is present...");
		}else {
			System.out.println("Logo is not present...");
		}
		System.out.println("------------------------------------------------------------------------");
	}
	
	// Quick Enquiry
	@FindBy(xpath="//div[@id='quick-inq-tab']")
	WebElement enquiry;
	public void verifyEnquiry() 
	{
		System.out.println(enquiry.getText());
		boolean result = enquiry.isDisplayed();
		if(result == true) {
			System.out.println("Quick Enquiry is available...");
		}else {
			System.out.println("Quick Enquiry is not available...");
		}		
		System.out.println("------------------------------------------------------------------------");
	}
	
	// Sign in section
	@FindBy(xpath="//a[text()=' Sign In / Register']")
	WebElement signin;
	public void verifySignIn()
	{
		System.out.println(signin.getText());
		
		boolean result = signin.isDisplayed();
		if(result == true) {
			System.out.println("Sign in and Register section is displayed...");
		}else {
			System.out.println("Sign in and Register section is not displayed...");
		}
		System.out.println("------------------------------------------------------------------------");
	    
	}
	
}