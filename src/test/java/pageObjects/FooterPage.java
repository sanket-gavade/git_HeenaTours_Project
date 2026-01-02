package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class FooterPage extends BasePage{

	public FooterPage(WebDriver driver) {
		super(driver);
	}
	
	//Copyright
	@FindBy(xpath="//p[text()='All Rights Reserved by © Heena Tours & Travels']")
	WebElement copyright;
	public void verifycopyright() 
	{
		boolean result = copyright.isDisplayed();
		if(result == true) 
		{
			System.out.println("Copyright is displayed...");
		}else {
			System.out.println("Copyright is not displayed...");
		}
		
		String text = copyright.getText();
		System.out.println("Text: "+text);
		System.out.println("---------------------------------------------------------------------------");
	       
	}
	
	//ScrollUp Icon
	@FindBy(xpath="//a[contains(@class,'scroll-to')]")
	WebElement scrollup;
	public void verifyScrollUpIcon() throws Exception 
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		boolean result = copyright.isDisplayed();
		if(result == true) 
		{
			System.out.println("Scroll Up Icon is displayed...");
		}else {
			System.out.println("Scroll Up Icon is not displayed...");
		}
		//js.executeScript("arguments[0].scrollIntoView(true);",scrollup);
		scrollup.click();
		System.out.println("Click on scrollup icon...");
		Thread.sleep(2000);
		WebElement element = driver.findElement(By.xpath("//img[@class='desktop-img']"));
		element.isDisplayed();
		boolean result1 = copyright.isDisplayed();
		if(result1 == true) 
		{
			System.out.println("Scroll Up Icon is Clickeble");
		}else {
			System.out.println("Scroll Up Icon is not clickeble...");
		}
		System.out.println("Scroll up successfully...");
	}
	
	
	
	@FindBy(xpath="//h4[text()='Quick Links']")
	WebElement quicklinks;
	public void verifyQuickLinks() 
	{
		boolean result= quicklinks.isDisplayed();
		if(result == true) {
			System.out.println("Quick links are displayed...");
		}
		else 
		{
			System.out.println("Quick links are not displayed...");
			
		}
		System.out.println("---------------------------------------------------------------------------");
	       
	}
	
	// Quick Links
		@FindBy(xpath="((//div[@class='footer-link-box']//li)//a)")
		List<WebElement>links;
		public void verifylinks() {
			JavascriptExecutor js = (JavascriptExecutor) driver;	
			System.out.println("Total links are: "+links.size());
		try {
			for(int i=1;i<=12;i++)
			{
				
		WebElement element = driver.findElement(By.xpath("((//div[@class='footer-link-box']//li)//a)["+i+"]"));
		
			 
		js.executeScript("arguments[0].scrollIntoView(true);",element);
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.moveToElement(element).build().perform();
		
		Thread.sleep(1000);
		String text = element.getText();
		System.out.println("Text: "+text);
		
		//element.click();
		Thread.sleep(4000);
    	System.out.println("Current URL: "+driver.getCurrentUrl());
		System.out.println("Title: "+driver.getTitle());
		System.out.println("---------------------------------------------------------------------------");
        
			}
			}
			catch(Exception e) 
			{
				e.printStackTrace();
			}	
	     }
		
		// Domestic Tours Links
		@FindBy(xpath="((//div[@class='footer-link-box']//li)//a)")
		List<WebElement>domestictours;
		public void verifydomestictourlinks() {
			JavascriptExecutor js = (JavascriptExecutor) driver;	
			System.out.println("Total links are: "+links.size());
		try {
			for(int i=13;i<=27;i++)
			{
				
		WebElement element = driver.findElement(By.xpath("((//div[@class='footer-link-box']//li)//a)["+i+"]"));
		
			 
		js.executeScript("arguments[0].scrollIntoView(true);",element);
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.moveToElement(element).build().perform();
		
		Thread.sleep(1000);
		String text = element.getText();
		System.out.println("Text: "+text);
		
		//element.click();
		Thread.sleep(4000);
    	System.out.println("Current URL: "+driver.getCurrentUrl());
		System.out.println("Title: "+driver.getTitle());
		System.out.println("---------------------------------------------------------------------------");
        
			}
			}
			catch(Exception e) 
			{
				e.printStackTrace();
			}	
	     }

		//Special Tours Links
		@FindBy(xpath="//h4[text()='Special Tours']")
		WebElement specialtours;
		public void verifySpecialTours() throws Exception 
		{
			JavascriptExecutor js = (JavascriptExecutor) driver;
			boolean result = specialtours.isDisplayed();
			if(result == true) {
				System.out.println("Special Tours is displayed...");
			}else {
				System.out.println("Special Tours is not displayed...");
			}
			
			String text= specialtours.getText();
			System.out.println("Text: "+text);
			WebElement element = driver.findElement(By.xpath("((//div[@class='footer-link-box']//li)//a)[28]"));
			
			js.executeScript("arguments[0].scrollIntoView(true);",element);
			Thread.sleep(2000);
			
			Actions act = new Actions(driver);
			act.moveToElement(element).build().perform();
			Thread.sleep(1000);
			
			element.click();
			Thread.sleep(2000);
			System.out.println("Current URL: "+driver.getCurrentUrl());
			System.out.println("Title: "+driver.getTitle());
			System.out.println("---------------------------------------------------------------------------");
		       
		}

		// Social Media Icons
		@FindBy(xpath="((//div[@class='footer-social-icons'])//a)")
		List<WebElement>icons;
		public void checkicons() throws Exception 
		{
			JavascriptExecutor js = (JavascriptExecutor) driver;
			System.out.println("Total icons are present: "+icons.size());
			for(int i=1;i<=7;i++) 
			{
				WebElement element= driver.findElement(By.xpath("((//div[@class='footer-social-icons'])//a)["+i+"]"));
				Thread.sleep(1000);
						 
				js.executeScript("arguments[0].scrollIntoView(true);",element);
				Thread.sleep(1000);
				Actions act = new Actions(driver);
				act.moveToElement(element).build().perform();
				
				Thread.sleep(1000);
				
				element.click();
				Thread.sleep(2000);
				
				System.out.println("Current URL: "+driver.getCurrentUrl());
				System.out.println("Title: "+driver.getTitle());
				System.out.println("---------------------------------------------------------------------------");

				
				//driver.close();
								
			}
		}
		
}


