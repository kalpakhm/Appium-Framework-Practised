package org.Kalpak.TestUtils;

import java.io.IOException;

import org.Kalpak.pageObjects.utils.AppiumUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import io.appium.java_client.AppiumDriver;

public class Listeners extends AppiumUtils implements ITestListener
{
	
	    ExtentTest test;
		ExtentReports extent=ExtentReporterNG.getReporterObject();
		AppiumDriver driver;
		
	public void onTestStart(ITestResult result) {
		 test = extent.createTest(result.getMethod().getMethodName());
	  }
	
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, "Test Passed");
	  }
	
	public void onTestFailure(ITestResult result) {
	    test.fail(result.getThrowable());//throw errors
	    
	    try {
			driver=(AppiumDriver)result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} 
	    try {
		    test.addScreenCaptureFromPath(getScreenShotPath(driver, result.getMethod().getMethodName()), result.getMethod().getMethodName());
	    }
	    catch(IOException e) {
	    	e.printStackTrace();
	    }
	  }
	public void onTestSkipped(ITestResult result) {
		    // not implemented
		  }
	public void onFinish(ITestContext context) {
		    extent.flush();
		  }
	
	

	
}
