package org.Kalpak.pageObjects.IOS;

import org.Kalpak.pageObjects.utils.IOSActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class Homepage extends IOSActions {
	
	IOSDriver driver;
	
	public Homepage(IOSDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@iOSXCUITFindBy(accessibility="Alert Views")
	private WebElement Alert_Views;
	//driver.findElement(AppiumBy.accessibilityId("Alert Views")).click();
	
	@iOSXCUITFindBy(iOSClassChain="**/XCUIElementTypeStaticText[`name=='Text Entry'`]")
	private WebElement text_entry;
	//driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name=='Text Entry'`]")).click();

	public Alertviews selectAlertViews()
	{
		Alert_Views.click();
		return new Alertviews(driver);
	}
	
}
