package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class HeaderContainerPage extends BasePage{

	public HeaderContainerPage(WebDriver driver) {
		super(driver);
	}

	// Domestic group tours
		@FindBy(xpath="((//div[@class='dropdown-menu-wrapper'])[1]//li)")
		List<WebElement> dlinks;
		public void verifyDomesticTourLinks() 
		{
			WebElement element1 = driver.findElement(By.xpath("//a[text()='Domestic Group Tours ']"));
			element1.click();
			System.out.println("Total links size is: "+dlinks.size());
			try {
				for(int i=1;i<=19;i++)
				{
					
			
			WebElement links=driver.findElement(By.xpath("((//div[@class='dropdown-menu-wrapper'])[1]//li)["+i+"]"));
			
			Actions act = new Actions(driver);
			act.moveToElement(links).build().perform();
			Thread.sleep(1000);
			String text = links.getText();
			System.out.println("Text: "+text);
			
			links.click();
			Thread.sleep(1000);
			System.out.println("Current URL: "+driver.getCurrentUrl());
		    System.out.println("Title: "+driver.getTitle());
		    System.out.println("-----------------------------------------------------------------------------------");
		    Thread.sleep(2000);
		    WebElement element = driver.findElement(By.xpath("//a[text()='Domestic Group Tours ']"));
		    element.click();
		    
		    }
	        }catch(Exception e)
			{
		 e.printStackTrace();
	        }
	        }
		
		// Global Group Tour
		@FindBy(xpath="((//div[@class='dropdown-menu-wrapper'])[2]//li)")
		List<WebElement> global;
		public void verifyGlobalTour() throws Exception 
		{
			WebElement element = driver.findElement(By.xpath("//a[text()='Global Group Tours ']"));
			element.click();
			System.out.println("Total links is: "+global.size());
			
			try{
				for(int i=1;i<=16;i++) 
			
			{
				WebElement list = driver.findElement(By.xpath("((//div[@class='dropdown-menu-wrapper'])[2]//li)["+i+"]"));
				
				Actions act = new Actions(driver);
				act.moveToElement(list).build().perform();
				Thread.sleep(1000);
				
				String text = list.getText();
				System.out.println("Text: "+text);
				
				list.click();
				Thread.sleep(2000);
				System.out.println("Current URL: "+driver.getCurrentUrl());
				System.out.println("Title: "+driver.getTitle());
				System.out.println("-----------------------------------------------------------------------------------");
				Thread.sleep(2000);
				
				WebElement element2 = driver.findElement(By.xpath("//a[text()='Global Group Tours ']"));
				element2.click();
				
				
			}
		}catch(Exception e) 
			{
			e.printStackTrace();
		}
		}
		
		// Special Tour
		@FindBy(xpath="(//div[@class='dropdown-menu-wrapper'])[3]//li")
		List<WebElement>specialtour;
		public void verifySpecialTour() throws Exception 
		{
			WebElement element = driver.findElement(By.xpath("//a[text()='Special Tours ']"));
			element.click();
			System.out.println("Total link size is: "+specialtour.size());
			
			for(int i=1;i<=1;i++) 
			{
				WebElement list = driver.findElement(By.xpath("((//div[@class='dropdown-menu-wrapper'])[3]//li)["+i+"]"));
				Actions act = new Actions(driver);
				act.moveToElement(list).build().perform();
				
				String text = list.getText();
				System.out.println("Text: "+text);
				
				list.click();
				Thread.sleep(2000);
				System.out.println("Current URL: "+driver.getCurrentUrl());
				System.out.println("Tilte: "+driver.getTitle());
				System.out.println("----------------------------------------------------------------------------------");
			}
		}
		
		// All Tours
		@FindBy(xpath="(//a[text()='All Tours'])[1]")
		WebElement alltours;
		public void verifyAllTours() throws Exception 
		{
			String text = alltours.getText();
			System.out.println("Text: "+text);
			Thread.sleep(2000);
			alltours.click();
			Thread.sleep(2000);
			System.out.println("Current URL: "+driver.getCurrentUrl());
			System.out.println("Title: "+driver.getTitle());
			System.out.println("----------------------------------------------------------------------------------");
			
			
		}
		
		// Club Class Tours
		@FindBy(xpath="(//a[text()='Club Class Tours'])[1]")
		WebElement clubclasstours;
		public void verifyClubClassTours() throws Exception 
		{
			String text = clubclasstours.getText();
			System.out.println("Text: "+text);
			Thread.sleep(1000);
			
			clubclasstours.click();
			Thread.sleep(1000);
			System.out.println("Current URL: "+driver.getCurrentUrl());
			System.out.println("Title: "+driver.getTitle());
			System.out.println("----------------------------------------------------------------------------------");
						
		}
		
		// Customized Tours
		@FindBy(xpath="(//a[text()=' Customized Tours'])[1]")
		WebElement customizedtours;
		public void verifyCustomizedTours() throws Exception 
		{
			String text = customizedtours.getText();
			System.out.println("Text: "+text);
			Thread.sleep(1000);
			
			customizedtours.click();
			Thread.sleep(1000);
			System.out.println("Current URL: "+driver.getCurrentUrl());
			System.out.println("Title: "+driver.getTitle());
			System.out.println("----------------------------------------------------------------------------------");			
		}
		
		// Search Icon
		@FindBy(xpath="//span[text()='search']")
		WebElement search;
		public void verifySearch() throws Exception 
		{
			boolean result = search.isDisplayed();
			if(result == true) {
				System.out.println("Search Button is displayed...");
			}
			else 
			{
					System.out.println("Search Button is not displayed...");
				}
			String text = search.getText();
			System.out.println("Text: "+text);
			Thread.sleep(1000);
			
			search.click();
			Thread.sleep(1000);
			System.out.println("Current URL: "+driver.getCurrentUrl());
			System.out.println("Title: "+driver.getTitle());
			System.out.println("----------------------------------------------------------------------------------");			
			
			WebElement entertext = driver.findElement(By.xpath("//input[@id='keywords']"));
			entertext.sendKeys("Kashmir");
			
			WebElement submit = driver.findElement(By.xpath("(//button[text()='Submit'])[1]"));
			submit.click();
			
			WebElement searchresult = driver.findElement(By.xpath("(//div[@class='container'])[4]"));
			
			boolean result1 =  searchresult.isDisplayed();
			if(result1 == true) {
				System.out.println("Result is displayed...");
			}
			else {
				System.out.println("Result is not displayed...");
			}
			}
		}
		
