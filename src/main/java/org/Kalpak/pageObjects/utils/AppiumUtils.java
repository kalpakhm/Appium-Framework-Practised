package org.Kalpak.pageObjects.utils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;

public class AppiumUtils {
	
	//AppiumDriver driver;
	public AppiumDriverLocalService service;
	
//	public AppiumUtils(AppiumDriver driver) {
//		this.driver=driver;
//	}
	
	public AppiumDriverLocalService startAppiumServer(String ipAddress,int portno)
	{
		 service = new AppiumServiceBuilder()
					.withAppiumJS(new File("/usr/local/lib/node_modules/appium/build/lib/main.js"))
					.withIPAddress(ipAddress)
					.usingPort(portno)
					.withArgument(GeneralServerFlag.BASEPATH, "/wd/hub") // Add this line if needed
				    .withEnvironment(Map.of("ANDROID_HOME", "/Users/kalpakhm/Library/Android/sdk")) // Pass the variables directly
				    .build();
			service.start();
			return service;
	}	
	
	public void waitForElementToAppear(WebElement waitelement,AppiumDriver driver) 
	{

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		wait.until(ExpectedConditions.attributeContains(waitelement,"attributeName","value"));

	}
	
	public String getScreenShotPath(AppiumDriver driver,String testCaseName) throws IOException 
	{
		File source=driver.getScreenshotAs(OutputType.FILE);
		String destinationFile=System.getProperty("user.dir")+"/reports"+testCaseName+".png";
		FileUtils.copyFile(source, new File(destinationFile));
		return destinationFile;
		//1.capture and place in folder  2. extent report pick file and attach to report
	}
	
	}
