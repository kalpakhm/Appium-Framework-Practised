package org.Kalpak.TestUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.Kalpak.pageObjects.IOS.Homepage;
import org.Kalpak.pageObjects.utils.AppiumUtils;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;

public class IOSBasetest extends AppiumUtils{
	
	public IOSDriver driver;
	public AppiumDriverLocalService service;
	//public Homepage homepage;
	
	@BeforeClass
		public void AppiumTest() throws URISyntaxException, IOException 
	{
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"/src/main/java/org/Kalpak/resources/data.properties");
		prop.load(fis);
		String ipAddress=prop.getProperty("ipAddress");
		String portno=prop.getProperty("portno");
		String iosDeviceName=prop.getProperty("iosDeviceName");
		fis.close();
		
		service=startAppiumServer(ipAddress,Integer.parseInt(portno));
	
	// ✅ Set XCUITest options
	XCUITestOptions options = new XCUITestOptions();
	options.setDeviceName(iosDeviceName);
	//options.setChromedriverExecutable("/usr/local/bin/chromedriver");//for hybrid mandatory 
	options.setApp("/Users/kalpakhm/Library/Developer/Xcode/DerivedData/UIKitCatalog-cndcaktisbqjdcazzprjxpkwfzix/Build/Products/Debug-iphonesimulator/UIKitCatalog.app");
	options.setPlatformVersion("17.2");
	//Appium--->web driver Agent --->IOS Apps
	
	options.setWdaLaunchTimeout(Duration.ofSeconds(20));// ✅ Prevent Appium from creating a new simulator
	
	
	
	 driver = new IOSDriver(service.getUrl(), options);
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	// new Homepage(driver); //created here only as it is firstpage displayed so created object here only for IOSBasics
	}
	
	 
	@AfterClass
	public void teardown() 
	{
	System.out.println("\n===== Test Execution Completed Successfully =====");
	driver.quit();
	service.stop();
	
	}
	
	
	
	

}
