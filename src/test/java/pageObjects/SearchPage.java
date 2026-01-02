package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchPage extends BasePage{

	public SearchPage(WebDriver driver) {
		super(driver);
		
	}

	@FindBy(xpath="(//span[text()='Select Destination'])[1]")
	WebElement selectdestination;
	public void verifySelectDestination() 
	{
		selectdestination.click();
		WebElement element = driver.findElement(By.xpath("//input[@class='select2-search__field']"));
		element.sendKeys("Kashmir");
		element.sendKeys(Keys.ENTER);
	}
	
	@FindBy(xpath="//textarea[@class='select2-search__field']")
	WebElement selectduration;
	public void verifySelectDuration() 
	{
		selectduration.click();
		WebElement selectdays =driver.findElement(By.xpath("(//input[@class='form-check-input'])[4]"));
		selectdays.click();
	}
	
	@FindBy(xpath="//span[text()='Select Month']")
	WebElement selectmonth;
	public void verifySelectMonth() 
	{
		selectmonth.click();
		WebElement element = driver.findElement(By.xpath("//input[@class='select2-search__field']"));
		element.sendKeys("December");
		element.sendKeys(Keys.ARROW_DOWN);
		element.sendKeys(Keys.ENTER);
		
	}
	
	@FindBy(xpath="//button[text()='Search Tours']")
	WebElement searchbtn;
	public void verifySearchBtn() 
	{
		searchbtn.click();
		WebElement element = driver.findElement(By.xpath("//button[text()='Clear']"));
		element.click();
	}
}
