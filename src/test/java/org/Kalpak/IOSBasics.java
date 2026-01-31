package org.Kalpak;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.Kalpak.TestUtils.IOSBasetest;
import org.Kalpak.pageObjects.IOS.Alertviews;
import org.Kalpak.pageObjects.IOS.Homepage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class IOSBasics extends IOSBasetest{
	
	@Test
	public void IOSBasicstest() 
	{
		Homepage homepage =new Homepage(driver); //
		Alertviews alertviews=homepage.selectAlertViews();
		//driver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"Text Entry\"]"));
		
		alertviews.entername_alert("kalpak");
		//driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name=='Text Entry'`]")).click();
		//driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeAlert")).sendKeys("kalpak hm");
		//driver.findElement(AppiumBy.iOSNsPredicateString("name == \"OK\"")).click();
		
		String Actual_toastmsg=alertviews.getToast();
		AssertJUnit.assertEquals(Actual_toastmsg, "A message should be a short, complete sentence.");
//		//driver.findElement(AppiumBy.iOSNsPredicateString("type=='XCUIElementTypeStaticText' AND value == 'Confirm / Cancel'")).click();
//		driver.findElement(AppiumBy.iOSNsPredicateString("type=='XCUIElementTypeStaticText' AND value BEGINSWITH[c] 'confirm' ")).click();
//		//driver.findElement(AppiumBy.iOSNsPredicateString("type=='XCUIElementTypeStaticText' AND value ENDSWITH[c] '/ Cancel'")).click();
//		
//		String txt = driver.findElement(AppiumBy.iOSNsPredicateString("name BEGINSWITH[c] 'A message'")).getText();//CONTAINS[c] 'A message'
//	    System.out.println(txt);
		
		alertviews.toast_Confirm();
		//driver.findElement(AppiumBy.accessibilityId("Confirm")).click();
	}

}
