package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class QuickEnquiry extends BasePage{

	public QuickEnquiry(WebDriver driver) {
		super(driver);
	}
	
	//Click Quick Enquiry
	@FindBy(xpath="//div[@id='quick-inq-tab']")
	WebElement quickenquiry;
	public void verifyQuickEnquiry() 
	{
		quickenquiry.click();
		
	}
	
	// Enter Name
	@FindBy(xpath="(//input[@name='name1'])[1]")
	WebElement name;
	public void enterName() 
	{
		name.sendKeys("Dhananjay Mane");
	}
	
	//Enter Number
	@FindBy(xpath="(//input[@name='mobile'])[1]")
	WebElement mobile;
	public void enterMobileNum() 
	{
		mobile.sendKeys("1234567890");
	}
	
	//Enter Email
	@FindBy(xpath="(//input[@name='email'])[2]")
	WebElement email;
	public void enterEmail() 
	{
		email.sendKeys("dhanajaymane420@gmail.com");
	}
	
	// Click Destination
	@FindBy(xpath="(//span[text()='Select Destination'])[2]")
	WebElement destination;
	public void clickOnDestination() 
	{
		destination.click();
		
	}
	
	// Select Destination
	@FindBy(xpath="//input[@type='search']")
	WebElement list;
	public void selectDestination() throws Exception 
	{
		
	    list.sendKeys("Kerala");
     	Thread.sleep(1000);
     	list.sendKeys(Keys.ARROW_DOWN);
     	list.sendKeys(Keys.ENTER);

		
	}
	
	// Select Date
	@FindBy(xpath="(//input[@id='dateintrest'])[1]")
	WebElement date;
	public void clickOnDate() 
	{
		date.click();
		WebElement element = driver.findElement(By.xpath("(//td[@class='day'])[17]"));
		element.click();
	}
	
	// Enter tourist number
	@FindBy(xpath="(//input[@name='notourist'])[1]")
	WebElement touristnum;
	public void clickOnTouristNum() 
	{
		touristnum.click();
		touristnum.sendKeys("2");
	}
	
	// Select Heena Office
	@FindBy(xpath="//span[@id='select2-branch-container']")
	WebElement selectoffice;
	public void SelectOffice() 
	{
		selectoffice.click();
		WebElement element = driver.findElement(By.xpath("//input[@class='select2-search__field']"));
		element.sendKeys("Pune");
		element.sendKeys(Keys.ARROW_DOWN);
		element.sendKeys(Keys.ENTER);
	}
	
	// Enter in Comment section
	@FindBy(xpath="(//textarea[@id='comment'])[1]")
	WebElement comment;
	public void enterComment()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", comment);
		comment.sendKeys("Ha maza bayko parvati...");
	}
	
	// Handle Captcha
	@FindBy(xpath="(//iframe[@title='reCAPTCHA'])[1]")	
	WebElement iframe;
	public void verifyCaptcha() 
	{
		iframe.click();
		
	}
	
	// Submit
	@FindBy(xpath="(//button[text()='Submit'])[2]")
	WebElement submit;
	public void clicksubmit() 
	{
		
			System.out.println(submit.getText()+ ": Submitted... " );
		}
	}
