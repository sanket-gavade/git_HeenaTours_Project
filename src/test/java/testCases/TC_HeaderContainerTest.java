package testCases;

import org.testng.annotations.Test;

import pageObjects.HeaderContainerPage;
import testBase.BaseClass;

public class TC_HeaderContainerTest extends BaseClass{

	@Test
	public void verifyHeaderContainer() throws Exception {
		
		HeaderContainerPage hcp = new HeaderContainerPage(driver);
		hcp.verifyDomesticTourLinks();
		hcp.verifyGlobalTour();
		hcp.verifySpecialTour();
		hcp.verifyAllTours();
		hcp.verifyClubClassTours();
		hcp.verifyCustomizedTours();
		hcp.verifySearch();
		
	}
}
