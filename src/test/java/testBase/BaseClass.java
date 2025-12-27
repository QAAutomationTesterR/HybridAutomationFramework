package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	public static WebDriver driver;
	
	Properties p;
	
	FileInputStream fin;
	
	public Logger logger;

	@Parameters({"browser","os"})
	@BeforeClass(groups = {"Sanity","Regression"})
	public void setup(String browser,String os) throws IOException
	{
		
		p = new Properties();
		fin =new FileInputStream(".//src/test/resources/config.properties");
		p.load(fin);
		
		logger = LogManager.getLogger(this.getClass());
		
		if(p.getProperty("env_execution").equalsIgnoreCase("remote"))
		{
			System.out.println("Remote Execution just begin");
			DesiredCapabilities dc = new DesiredCapabilities();
			
			switch (browser.toUpperCase()) {
			case "CHROME": dc.setBrowserName("chrome");break;
			case "EDGE": dc.setBrowserName("MicrosoftEdge");break;
			default: System.out.println("Valid Browser is not Provided"); return;
				
			}
			
			switch (os.toUpperCase()) {
			case "WINDOWS": dc.setPlatform(Platform.WIN11);break;
			case "MAC": dc.setPlatform(Platform.MAC);break;
			default: System.out.println("Valid OS is not Provided"); return;
				
			}
			
			String huburl = " http://192.168.1.10:4444/wd/hub";
			
			 driver = new RemoteWebDriver(new URL(huburl), dc);
		
		}
		else if(p.getProperty("env_execution").equalsIgnoreCase("local"))
		{
			
		switch (browser.toUpperCase()) {
		case "CHROME": driver = new ChromeDriver(); 	break;
		case "EDGE": driver = new EdgeDriver(); 	break;
		case "FIREFOX": driver = new FirefoxDriver(); 	break;
		default: System.out.println("No valid Driver is provided"); return;
			
		}
		}
		//driver = new ChromeDriver();
		driver.get(p.getProperty("Url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
	}
	
	@AfterClass(groups = {"Sanity","Regression"})
	public void tearDown()
	{
		
		System.out.println("Execution is Completed");
		driver.quit();
	}
	
	public  String attachScreenshot(String name)
	{
SimpleDateFormat df = new SimpleDateFormat("yyyyMMddddhhmmss");
		
		Date dt = new Date();
		
		String date = df.format(dt);
		
		TakesScreenshot Sc = (TakesScreenshot) driver;
		
		File source = Sc.getScreenshotAs(OutputType.FILE);
		
		String path =System.getProperty("user.dir")+"\\Screenshots\\"+name+date+".png";
		
		System.out.println("Image Path is: "+ path);
		
		File target = new File(path);
		
		source.renameTo(target);
		
		return path;
		
	}
	
public String randomAlphabetic(int num)
{
	String alpha = RandomStringUtils.randomAlphabetic(num);
	
	return alpha;
	
}

public String randomNumeric(int num)
{
	String numeric = RandomStringUtils.randomNumeric(num);
	
	return numeric;
	
}

public String randomAlphaNumeric(int num)
{
	String Alphanumeric = RandomStringUtils.randomAlphabetic(num)+"#@&"+RandomStringUtils.randomNumeric(num);
	
	return Alphanumeric;
	
}




}
