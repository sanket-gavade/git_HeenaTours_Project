package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
	
	public static WebDriver driver;
	
   // public Logger logger;
	
   //public Properties props;

	@BeforeMethod
    public void setup() throws Exception 
    {
		/*
    	logger=LogManager.getLogger(this.getClass());
    	
    	FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo\\eclipse-workspace\\VeenaWorldProject\\src\\test\\resources\\config.properties");
    	props = new Properties();
    	props.load(fis);
    	*/
    	driver= new ChromeDriver();
    	
    	driver.manage().deleteAllCookies();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	//driver.get(props.getProperty("baseURL"));
    	driver.get("https://www.heenatours.in/");
    	driver.manage().window().maximize();
    	
    }
	
    @AfterMethod
    public void tearDown() 
    {
    	driver.quit();
    }
    public String captureScreen(String tname) throws IOException 

	{

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

		TakesScreenshot takesScreenshot =(TakesScreenshot) driver;

		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\"+ tname + "_" + timeStamp + ".png";

		File targetFile = new File(targetFilePath);

		sourceFile.renameTo(targetFile);

		return targetFilePath;

	}

}
