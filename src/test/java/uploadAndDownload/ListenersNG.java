package uploadAndDownload;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ListenersNG {
	
	@Test
	public static ExtentReports getExtentReport()
	{
		
		ExtentSparkReporter spark = new ExtentSparkReporter(System.getProperty("user.dir")+"/ExtentReports/reports.html");
		spark.config().setDocumentTitle("Upload and Download");
		spark.config().setReportName("Web Automation Results");
		
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(spark);
		extent.setSystemInfo("QA Automation Tester", "Sourabh Deshpande");
		return extent;
		
		
		
	}

}
