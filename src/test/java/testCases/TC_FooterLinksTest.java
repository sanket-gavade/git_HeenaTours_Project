package testCases;

import org.testng.annotations.Test;

import pageObjects.FooterPage;
import testBase.BaseClass;

public class TC_FooterLinksTest extends BaseClass{
	
	@Test
	public void verifyFooterLinks() throws Exception 
	{
		FooterPage fp = new FooterPage(driver);
		fp.verifycopyright();
		fp.verifyScrollUpIcon();
		fp.verifyQuickLinks();
		fp.verifylinks();
		fp.verifydomestictourlinks();
//		fp.verifySpecialTours();
//		fp.checkicons();
	}

}
