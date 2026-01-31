package org.Kalpak;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.Kalpak.TestUtils.Androidbasetest;
import org.Kalpak.pageObjects.Android.FormPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class ecommerce_tc_03 extends Androidbasetest {


	@Test(groups= {"end2end"})	
	public void Fillform() throws InterruptedException
	{	
		
	  //  FormPage formpage = new FormPage(driver);
	    
	    formpage.setNameField("sapthami");
		//driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/nameField")).sendKeys("Sapthami");
	    //driver.hideKeyboard();
	    
	    formpage.setGender("Female");
	    //driver.findElement(By.xpath("//android.widget.RadioButton[@text='Female']")).click();
		
	    formpage.setCountrySelection("China");
	   // driver.findElement(By.id("android:id/text1")).click();
		//driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/spinnerCountry")).click();
	     // driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"China\"))"));
		//driver.findElement(By.xpath("//android.widget.TextView[@text='China']")).click();
		
		formpage.submitForm();
		//driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/btnLetsShop")).click();
	    
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Jordan 6 Rings\"))"));
		int product_count=driver.findElements(By.id("com.androidsample.generalstore:id/productName")).size();
		for(int i=0;i<product_count;i++) 
		{
			String product_name=driver.findElements(By.id("com.androidsample.generalstore:id/productName")).get(i).getText();
			
			if(product_name.equalsIgnoreCase("Jordan 6 Rings")) 
			{
				driver.findElement(By.id("com.androidsample.generalstore:id/productAddCart")).click();
			}
		}
		driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
		
		
		//verify added product in the cart page 
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.textToBe(By.id("com.androidsample.generalstore:id/toolbar_title"),"Cart"));
		String cart_product=driver.findElement(By.id("com.androidsample.generalstore:id/productName")).getText();
		AssertJUnit.assertEquals(cart_product, "Jordan 6 Rings");
	}
}
