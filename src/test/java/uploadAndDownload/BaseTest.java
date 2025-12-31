package uploadAndDownload;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.maven.surefire.shared.utils.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	WebDriver driver;
	HomePage homePage;
	
	@Test
	public WebDriver driverInitialize() throws IOException
	{
		
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/GlobalProperties.properties");
		
		prop.load(fis);
		
		String browserName = System.getProperty("browser") != null ? System.getProperty("browser") : prop.getProperty("browser");
		
		if(browserName.equalsIgnoreCase("chrome"))
		{
			
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			
		}
		
		if(browserName.equalsIgnoreCase("firefox"))
		{
			
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			
		}
		
		if(browserName.equalsIgnoreCase("edge"))
		{
			
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			
		}
		
		driver.manage().window().maximize();
		
		return driver;
		
		}
	
	
		@BeforeTest
		public void launchApp() throws IOException
		{
			
			driver = driverInitialize();
			
			
		}
		
		@AfterTest
		public void tearDown()
		{
			
			driver.quit();
			
		}
		
		@SuppressWarnings("deprecation")
		@Test
		public String getScreenshot(String failedTestCase) throws IOException
		{
			
			File source = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	 		
	 		String destinationFilePath = System.getProperty("user.dir")+"/Screenshots/"+failedTestCase+".jpeg";
	 		
	 		File destination = new File(destinationFilePath);
	 		
	 		FileUtils.copyFile(source, destination);
		
	 		return destinationFilePath;
			
		}
		
	
	

}
