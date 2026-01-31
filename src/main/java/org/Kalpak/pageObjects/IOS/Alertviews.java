package org.Kalpak.pageObjects.IOS;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.opentelemetry.api.internal.Utils;

public class Alertviews {
	
	IOSDriver driver;
	//GrandParent(AppiumUtils)->parent(IOSActions)->Alertviews
	public Alertviews(IOSDriver driver) {
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
		
	}

	@iOSXCUITFindBy(iOSClassChain="**/XCUIElementTypeStaticText[`name=='Text Entry'`]")
	private WebElement text_entry;
	//driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name=='Text Entry'`]")).click();
	
	@iOSXCUITFindBy(iOSClassChain="**/XCUIElementTypeAlert")
	private WebElement alert_field;
	//driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeAlert")).sendKeys("kalpak hm");
	
	@iOSXCUITFindBy(iOSNsPredicate="name == 'OK'")
	private WebElement ok;
	//driver.findElement(AppiumBy.iOSNsPredicateString("name == \"OK\"")).click();
	
	@iOSXCUITFindBy(iOSNsPredicate="type=='XCUIElementTypeStaticText' AND value == 'Confirm / Cancel'")
	private WebElement confirm_cancel;
	//driver.findElement(AppiumBy.iOSNsPredicateString("type=='XCUIElementTypeStaticText' AND value == 'Confirm / Cancel'")).click();

	//String txt = driver.findElement(AppiumBy.iOSNsPredicateString("name BEGINSWITH[c] 'A message'")).getText();//CONTAINS[c] 'A message'
	@iOSXCUITFindBy(iOSNsPredicate="name BEGINSWITH[c] 'A message'")
	private WebElement toast;
	
	//driver.findElement(AppiumBy.accessibilityId("Confirm")).click();
	@iOSXCUITFindBy(accessibility="Confirm")
	private WebElement confirm;
	
	//driver.findElement(AppiumBy.accessibilityId("Confirm")).click();
		@iOSXCUITFindBy(accessibility="Cancel")
		private WebElement cancel;
	
	

	public void entername_alert(String name) {
		text_entry.click();
		alert_field.sendKeys(name);
		ok.click();
	}
	
	
	
	public String getToast() {
		confirm_cancel.click();
		return toast.getText();
	}
	
	public void toast_Confirm() {
		confirm.click();
	}
}
