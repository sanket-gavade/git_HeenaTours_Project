package testCases;

import org.testng.annotations.Test;

import pageObjects.SigninAndRegisterPage;
import testBase.BaseClass;

public class TC_SigninAndRegisterTest extends BaseClass{
	
	@Test
	public void verifySigninAndRegister() 
	{
		SigninAndRegisterPage srp = new SigninAndRegisterPage(driver);
		srp.verifySigninAndRegister();
	}

}
