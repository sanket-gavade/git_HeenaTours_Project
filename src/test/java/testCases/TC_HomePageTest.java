package testCases;

import org.testng.annotations.*;

import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_HomePageTest extends BaseClass{
	
	@Test
	public void verifyHomePage() throws Exception 
	{
		HomePage hp = new HomePage(driver);
		hp.verifyLogo();
		hp.verifyEnquiry();
		hp.verifySignIn();

	}

}
