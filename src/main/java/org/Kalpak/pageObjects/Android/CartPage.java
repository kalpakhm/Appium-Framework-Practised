package org.Kalpak.pageObjects.Android;

import java.time.Duration;
import java.util.List;

import org.Kalpak.pageObjects.utils.AndroidActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class CartPage extends AndroidActions {
	
	AndroidDriver driver;
	//GrandParent(AppiumUtils)->parent(AndroidActions)->CartPage

	public CartPage(AndroidDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Cart']")
	private WebElement cart;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/productPrice")
	private List<WebElement> productprice;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/totalAmountLbl")
	private WebElement totalAmountLbl;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/termsButton")
	private WebElement tnc;
	
	@AndroidFindBy(className="android.widget.CheckBox")
	private WebElement CheckBox;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/btnProceed")
	private WebElement Proceed;
	
	@AndroidFindBy(id="android:id/button1")
	private WebElement close_tnc;
	
	public double getProductSum() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(cart));
		List<WebElement> product_prices = productprice;
		int count=product_prices.size();
		double total_sum =0;
		for(int i=0;i<count;i++) 
		{
			String prod_string=product_prices.get(i).getText();
			String prod_prize=prod_string.substring(1);
			double price=Double.parseDouble(prod_prize);
			 total_sum=total_sum+price;
		}
		return total_sum;
	}
	
	public double cartValidate() {
		WebElement Total_Purchase_Amount=totalAmountLbl;
		String F_amount_string=Total_Purchase_Amount.getText();
		double Final_amount=Double.parseDouble(F_amount_string.substring(1));
		return Final_amount;
		}
	
	public void acceptTermsAndConditions() {
		longPress(tnc);
		close_tnc.click();
	}
	
	public void submitOrder() {
		CheckBox.click();
		Proceed.click();
	}
	
	
}
