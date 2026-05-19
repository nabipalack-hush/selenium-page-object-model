package com.bit.support;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import com.bit.Util.Util;

public class ProductDetailsPage {

	@FindBy(how=How.XPATH, using="html/body/div[4]/header/section[3]/div/nav/ul/li[1]/a/b") 
	WebElement originElement;
	
	@FindBy(how=How.XPATH, using="html/body/div[4]/header/section[3]/div/nav/ul/li[1]/a/b") 
	WebElement addCartButton;
	
	@FindBy(how=How.XPATH, using="html/body/div[4]/header/section[3]/div/nav/ul/li[1]/a/b") 
	WebElement viewCartButton;
	@FindBy(xpath="xpath of products")
	List<WebElement> allColors;
	
	@FindBy(xpath="xpath of products")
	List<WebElement> allSize;
	@FindBy(xpath="html/body/div[4]/header/section[3]/div/nav/ul/li[1]/a/b")
	WebElement disElement;
	public void verifyPrice() {
		Util.verifyPriceDiscount(originElement, disElement, .75f);
	}
	
	public void selectcolor() {
		Util.clickOnElementByAttribute(allColors, "title", "blue");
	}
	public void selectSize() {
		Util.clickOnElementByText(allSize, "XS");
	}
	public void clickAddCart() {
		addCartButton.click();
	}
	
	public CheckOutPage clickViewCart() {
		viewCartButton.click();
		return new CheckOutPage();
	}
	
}
