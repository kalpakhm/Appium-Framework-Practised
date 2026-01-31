package org.Kalpak.pageObjects.Android;

import org.Kalpak.pageObjects.utils.AndroidActions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class FormPage extends AndroidActions {
	
	// 1️⃣ Declare AndroidDriver to interact with the mobile app
	AndroidDriver driver;
	
	// 2️⃣ Create a public constructor
    //    - Called when you create a FormPage object in your test
    public FormPage(AndroidDriver driver)//local for this method
	{
    	super(driver); // calling the parent class constructor and passing the driver argument
    	// 'this.driver' refers to the class-level variable above
        // 'driver' refers to the local parameter passed from the test class
		this.driver=driver;//by using this keyword making it to class level , "this" means class-level driver = local driver
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
    // 🔹 This line initializes all elements annotated with @AndroidFindBy in this class
    // PageFactory is a Selenium helper that automatically finds and assigns elements
    // AppiumFieldDecorator is used to handle Appium-specific elements (Android/iOS)
    // 'this' refers to the current class (FormPage)
    
	
    // 🔹 Locate elements using @AndroidFindBy annotation (specific to Appium)
    // This replaces the need for: driver.findElement(AppiumBy.id("..."))
	//		driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/nameField")).sendKeys("Sapthami");

	@AndroidFindBy(id="com.androidsample.generalstore:id/nameField")
	private WebElement namefield;
	
	//driver.findElement(By.xpath("//android.widget.RadioButton[@text='Female']")).click();
	@AndroidFindBy(xpath="//android.widget.RadioButton[@text='Female']")
	private WebElement Femaleoption;
	
	@AndroidFindBy(xpath="//android.widget.RadioButton[@text='Male']")
	private WebElement Maleoption;
	
	@AndroidFindBy(id="android:id/text1")
	private WebElement countrySelect;
    //driver.findElement(By.id("android:id/text1")).click();
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/btnLetsShop")
	//driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/btnLetsShop")).click();
	private WebElement shopButton;

	

public void setNameField(String name) 
{
	namefield.sendKeys(name);
	driver.hideKeyboard();
}

public void setGender(String gender) {
	if(gender.equalsIgnoreCase("Female")) 
	{
		Femaleoption.click();
		}
		else {
			Maleoption.click();
			}}

public void setCountrySelection(String country) {
	countrySelect.click();
	scrollToText(country);
	driver.findElement(By.xpath("//android.widget.TextView[@text='"+country+"']")).click();
}

public void submitForm() {
	shopButton.click();
}



}
	


