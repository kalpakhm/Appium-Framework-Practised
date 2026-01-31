package org.Kalpak.pageObjects.utils;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import io.appium.java_client.ios.IOSDriver;

public class IOSActions extends AppiumUtils {
	IOSDriver driver;
	public IOSActions(IOSDriver driver) {
		//super(driver);
		this.driver=driver;
	}
	
	public void touchAndHold(WebElement ele,int durationInSeconds) 
	{
				// Create parameter map first ✅
				Map<String,Object> params=new HashMap<>();
				params.put("element", ((RemoteWebElement)ele).getId());
				params.put("duration", durationInSeconds);
				
		        // Then execute the touch and hold gesture ✅
				driver.executeScript("mobile:touchAndHold", params);

	}
	
	public void scroll(WebElement ele) 
	{
		Map<String,Object> params=new HashMap<>();
		params.put("direction", "down");
		params.put("element", ((RemoteWebElement)ele).getId());
		driver.executeScript("mobile:scroll", params);
	}

}
