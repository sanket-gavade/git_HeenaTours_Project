package testCases;

import org.testng.annotations.Test;

import pageObjects.SearchPage;
import testBase.BaseClass;

public class TC_SearchPageTest extends BaseClass{
	
	@Test
	public void verifySearchModule() 
	{
		SearchPage sp = new SearchPage(driver);
		
		sp.verifySelectDestination();
		sp.verifySelectDuration();
		sp.verifySelectMonth();
		sp.verifySearchBtn();
	}

}
