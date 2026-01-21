package utils;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport {
	
	    private static ExtentReports extentReports; // UI of the report
//	    public static ExtentSparkReporter htmlReporter; // populate common info on the report
//	    public static ExtentTest test; // creating testcase entries in the report and update status of the test methods

	  
	    public static ExtentReports getExtentReports() {
	    	 if (extentReports == null) {
	    		String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	    		ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport_" + timeStamp + ".html");
	         
	            spark.config().setDocumentTitle("Automation Report"); //Title of the report
	            spark.config().setReportName("Functional Test Execution Summary");
	            
	            extentReports = new ExtentReports();         
	            extentReports.attachReporter(spark);
	            
	            extentReports.setSystemInfo("Tester", "Shinshinu");
	            extentReports.setSystemInfo("Environment", "DEV");
	            extentReports.setSystemInfo("Browser name", "Chrome");
	          
	        }
	        return extentReports;
	    }


}
	    
