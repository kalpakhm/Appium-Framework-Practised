package org.Kalpak.TestUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;
import java.util.Map;
import java.util.Properties;

import org.Kalpak.pageObjects.Android.FormPage;
import org.Kalpak.pageObjects.utils.AppiumUtils;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;

public class Androidbasetest extends AppiumUtils{
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	public FormPage formpage;
	
	@BeforeClass(alwaysRun=true)
		public void AppiumTest() throws IOException 
	{
		Properties prop = new Properties();
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"/src/main/java/org/Kalpak/resources/data.properties");
		 // Format: condition ? actionIfTrue : actionIfFalse
		String ipAddress=System.getProperty("ipAddress")!=null ? System.getProperty("ipAddress") : prop.getProperty("ipAddress");
		prop.load(fis);
		//String ipAddress=prop.getProperty("ipAddress");   written above 
		String portno=prop.getProperty("portno");
		String androidDeviceName=prop.getProperty("androidDeviceName");
		fis.close();
		
		service=startAppiumServer(ipAddress,Integer.parseInt(portno));
	
	UiAutomator2Options options = new UiAutomator2Options();
	options.setDeviceName(androidDeviceName);
	options.setChromedriverExecutable("/usr/local/bin/chromedriver");//for hybrid mandatory 
	options.setApp("/Users/kalpakhm/eclipse-workspace/appium/src/test/java/resources/General-Store.apk");
	
	 driver = new AndroidDriver(service.getUrl(), options);
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  formpage=new FormPage(driver);
	}
	
	 
	@AfterClass(alwaysRun=true)
	public void teardown() 
	{
	driver.quit();
	service.stop();
	
	}
	
	
}
