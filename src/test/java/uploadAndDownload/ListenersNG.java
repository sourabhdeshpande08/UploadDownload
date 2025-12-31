package uploadAndDownload;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ListenersNG {
	
	
	public ExtentReports getExtentReport()
	{
		
		ExtentSparkReporter spark = new ExtentSparkReporter(System.getProperty("user.dir")+"/ExtentReports/reports.html");
		spark.config().setDocumentTitle("UploadDownload");
		spark.config().setReportName("Web Automation Results");
		
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(spark);
		return extent;
		
		
		
	}
	
	

}
