package testCases;

import org.testng.annotations.Test;

import pageObjects.QuickEnquiry;
import testBase.BaseClass;

public class TC_QuickEnquiryTest extends BaseClass{
	
	@Test
	public void verifyQuickEnquiry() throws Exception {
	QuickEnquiry qp = new QuickEnquiry(driver);
	qp.verifyQuickEnquiry();
	qp.enterName();
	qp.enterMobileNum();
	Thread.sleep(1000);
	qp.enterEmail();
	qp.clickOnDestination();
	Thread.sleep(1000);
	qp.selectDestination();
	qp.clickOnDate();
	qp.clickOnTouristNum();
	qp.SelectOffice();
	qp.enterComment();
	//qp.verifyCaptcha();
	qp.clicksubmit();
	
	
	}
}
