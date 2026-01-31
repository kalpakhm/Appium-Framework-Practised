package org.Kalpak;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.List;

import org.Kalpak.TestUtils.Androidbasetest;
import org.Kalpak.pageObjects.Android.CartPage;
import org.Kalpak.pageObjects.Android.FormPage;
import org.Kalpak.pageObjects.Android.ProductCatalogue;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class ecommerce_tc_04  extends Androidbasetest{

	

	@Test(dataProvider="getData",groups= {"end2end"})
		public void Fillform(String name,String gender, String country) throws InterruptedException
	
		{
		
		//FormPage formpage=new FormPage(driver); created in the androidbasetes only
		
		//login_page
		formpage.setNameField(name);
		formpage.setGender(gender);
		formpage.setCountrySelection(country);
		formpage.submitForm();
		
		//Adding items to cart
		ProductCatalogue productCatalogue=new ProductCatalogue(driver);
		productCatalogue.addItemTOCartByIndex(0);
		productCatalogue.addItemTOCartByIndex(1);
		CartPage cartpage=productCatalogue.goToCartPage();	
		
		
		//Cart page validation
		Double totalsum=cartpage.getProductSum();
		Double Finalamount=cartpage.cartValidate();
		AssertJUnit.assertEquals(Finalamount, totalsum);
		System.out.println("finalamount "+Finalamount + " "+"totalsum "+totalsum);
		
		cartpage.acceptTermsAndConditions();
		cartpage.submitOrder();//created object with driver is stored in cartpage code line 52
		
	}
	
	@DataProvider
	public Object getData() {
		
		return new Object[][] {
			
			{"kalpak H M","Male","Bhutan"}
			
			};
		 
	}
}
