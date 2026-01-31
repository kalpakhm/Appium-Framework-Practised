package org.Kalpak.pageObjects.Android;

import java.util.List;

import org.Kalpak.pageObjects.utils.AndroidActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ProductCatalogue extends AndroidActions{
	
	AndroidDriver driver;
	
	public ProductCatalogue(AndroidDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/productAddCart")
	private List<WebElement> Addtocart;
	//driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).get(0).click();

	@AndroidFindBy(id="com.androidsample.generalstore:id/appbar_btn_cart")
	private WebElement Carticon;
	//driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();

	
	public void addItemTOCartByIndex(int index) {
		Addtocart.get(index).click();
	}
	
	public CartPage goToCartPage() throws InterruptedException {
		Carticon.click();
		Thread.sleep(2000);
		return new CartPage(driver);//creating the object to CartPage with sending driver
	}
}
