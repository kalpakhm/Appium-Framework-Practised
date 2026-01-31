package org.Kalpak.pageObjects.utils;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;

public class AndroidActions extends AppiumUtils{
	
	AndroidDriver driver;
	
	public AndroidActions(AndroidDriver driver) 
	{
		//super(driver);
		this.driver=driver;
	}
	
	
	
	public String scrollToText(String text_scroll) 
	{
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\""+ text_scroll +"\"))"));
		return text_scroll;
	}
	
	public void longPress(WebElement ele) {
		
		driver.executeScript("mobile: longClickGesture",
				  ImmutableMap.of(
						          "elementId",((RemoteWebElement)ele).getId(),  
		                          "duration",2000
		                         )
				            );
		}
	
	
	public void scrollToEnd() {
		boolean canScrollMore;
		do {
       canScrollMore=(boolean)((JavascriptExecutor) driver).executeScript("mobile:scrollGesture", ImmutableMap.of(
       		 "left",100,"top",100,"width",200,"height",200,
       		 "direction","down",
       		 "percent",3.0));
		   }
		      while(canScrollMore) ;   
		System.out.println("Reached the bottom of the scrollable view.");
	}
	
	
	public void dragAndDrop(WebElement drag_ele) {
		driver.executeScript("mobile:dragGesture", ImmutableMap.of(
	    		"element",((RemoteWebElement)drag_ele).getId(),
	    		"endX",620,
	    		"endY",550));
	}
	
	
	public void swipe(WebElement swipe_ele,String left) {
		driver.executeScript("mobile:swipeGesture", ImmutableMap.of(
				// "left",100,"top",100,"width",200,"height",200,  no need coz know the element id
				 "elementId",((RemoteWebElement) swipe_ele).getId(),
       		 "direction","left",
       		 "percent",0.75));

	}
	
	public void setActivityHome() {

		Activity activity=new Activity("com.androidsample.generalstore","com.androidsample.generalstore.MainActivity");
		driver.startActivity(activity);
		 ((JavascriptExecutor) driver).executeScript(
		            "mobile:startActivity",
		            ImmutableMap.of("intent","com.androidsample.generalstore/com.androidsample.generalstore.MainActivity"
		            ));
	}
	
}
