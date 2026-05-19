package com.bit.support;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.LoadableComponent;

import com.bit.Util.Util;

import junit.framework.Assert;

public class MenPage extends LoadableComponent<MenPage>{
	
	private WebDriver dr;
	
	public MenPage(WebDriver m) {
		dr=m;
		PageFactory.initElements(dr, this);
	}
	
	@FindBy(id="fghggewfgrhty")
	WebElement womenLink;
	
	@FindBy(xpath="xpath of submenu")
	List<WebElement> menOptions;
	public WomenPage clickWomenLink() {
		
		return new WomenPage(dr);
	}
	
	public TShirtPage clickOnTshirt() {
		Util.clickOnElementByText(menOptions, "TSHIRT");
		return new TShirtPage(dr);
	}

	@Override
	protected void isLoaded() throws Error {
		System.out.println("IsLoad");
		Assert.assertTrue(1>2);
	}
	
	@Override
	protected void load() {
		dr.get("durect URL of that page");
		System.out.println("Load");
		
	}

//	 @Override
//	protected void isLoaded() throws Error {
//			//verify all the critical elements of that specific page 
//			Assert.assertTrue(dr.getTitle().contains(Data.contactUspageTitle));
//			Assert.assertTrue(dr.getCurrentUrl().equals(Data.contactUsPageUrl));
//			System.out.println("Executed ContactUs IsLoaded Method***************************");
//		}
//
//	@Override
//	protected void load() {
//		dr.get("https://www.eshopper24.com/contactus");
//		System.out.println("Executed ContactUs Load Method***************************");
//	}


}
