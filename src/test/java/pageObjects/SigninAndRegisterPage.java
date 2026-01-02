package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SigninAndRegisterPage extends BasePage{
 
	public SigninAndRegisterPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//a[text()=' Sign In / Register']")
	WebElement signin;
	public void verifySigninAndRegister() 
	{
		signin.click();
		System.out.println("----------------------------------------------------------------------------------------------");

		WebElement welcomeback = driver.findElement(By.xpath("(//div[text()='Welcome back!'])[2]"));
		boolean result = welcomeback.isDisplayed();
		if(result == true) {
			System.out.println("We are on login page - 'Welcome back is displayed...'");
		}else {
			System.out.println("Login page is not displayed...");
		}
		
		WebElement username = driver.findElement(By.xpath("//input[@id='username']"));
		username.sendKeys("1234567890");
		System.out.println("Entered Mobile No...");
		
		WebElement checkbox = driver.findElement(By.xpath("//input[@type='checkbox']"));
		checkbox.click();
		System.out.println("Clicked on checkbox...");
		WebElement sendotp = driver.findElement(By.xpath("//button[text()='SEND OTP']"));
		String text = sendotp.getText();
		System.out.println("Text: "+text);
		System.out.println("----------------------------------------------------------------------------------------------");

		// Click On create account
		WebElement createaccount = driver.findElement(By.xpath("//a[text()='Create Account']"));
		createaccount.click();
		
		WebElement createpage = driver.findElement(By.xpath("//p[text()='Create Account']"));
		boolean result1 = createpage.isDisplayed();
		if(result1 == true) {
			System.out.println("We are on - Create Account Page");
		}else {
			System.out.println("Create Account page is not displayed...");
		}
		WebElement mobile = driver.findElement(By.xpath("//input[@id='mobile']"));
		mobile.sendKeys("1234567893");
		System.out.println("Entered mobile number...");
		
		WebElement email = driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("abcdefg@gmail.com");
		System.out.println("Entered email...");
		
		WebElement btnCreateAccount = driver.findElement(By.xpath("//button[text()='CREATE ACCOUNT']"));
		btnCreateAccount.click();
		 
		WebElement password = driver.findElement(By.xpath("//input[@id='password_reg']"));
		password.sendKeys("12345678");
		 System.out.println("Password entered...");
		 
		WebElement btnCreateAccount2 = driver.findElement(By.xpath("//button[text()='CREATE ACCOUNT']"));
		String text1 = btnCreateAccount2.getText();
		System.out.println("Text: "+text1);
		System.out.println("----------------------------------------------------------------------------------------------");
	}

}
