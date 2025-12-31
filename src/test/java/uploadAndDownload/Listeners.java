package uploadAndDownload;


import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;


public class Listeners extends BaseTest implements ITestListener{
	
	WebDriver driver;
	
	ExtentReports extent = ListenersNG.getExtentReport();
	
	ExtentTest test;
	ThreadLocal<ExtentTest> thread=new ThreadLocal<>();
	String destinationFilePath;
	
	
	@Override
	public void onTestStart(ITestResult result)
	{
		
		test = extent.createTest(result.getMethod().getMethodName());
		thread.set(test);
		
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
	    
		//thread.get().log(Status.PASS, "The test case "+result.getMethod().getMethodName()+" is passed.");
		thread.get().pass(result.getTestName());
		
	  }
	
	
	@Override
	public void onTestFailure(ITestResult result) {
	    
		thread.get().fail(result.getThrowable());
			
		try {
		driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch(Exception e)
		{
			
			e.printStackTrace();
			
		}
		
		try {
		destinationFilePath =  getScreenshot(result.getMethod().getMethodName());
		} catch(Exception e)
		{
			e.printStackTrace();
			
		}
		
		thread.get().addScreenCaptureFromPath(destinationFilePath, result.getMethod().getMethodName());
		
	  }
	
	@Override
	public void onFinish(ITestContext context) {
	    extent.flush();
	  }
	
	

}
