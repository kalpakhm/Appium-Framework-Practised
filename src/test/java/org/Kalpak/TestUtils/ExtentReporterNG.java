package org.Kalpak.TestUtils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

	
		  static ExtentReports extent;//made static 
		public static ExtentReports getReporterObject() {
			
			//ExtentReport, ExtentSparkReporter
			String  path=System.getProperty("user.dir")+"/reports/index.html";
			ExtentSparkReporter reporter =new ExtentSparkReporter(path);
			reporter.config().setReportName("Android Automation Result");
			reporter.config().setDocumentTitle("TEST RESULTS");
			
			 extent=new ExtentReports();
			extent.attachReporter(reporter);
			extent.setSystemInfo("Tester", "Kalpak H M");
			return extent;
		}
	
	
}
