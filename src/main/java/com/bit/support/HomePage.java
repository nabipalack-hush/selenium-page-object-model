package com.bit.support;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	private WebDriver dr;
	public HomePage(WebDriver h) {
		dr=h;
		PageFactory.initElements(dr, this);
	}
	
	@FindBy(how=How.XPATH, using="html/body/div[4]/header/section[3]/div/nav/ul/li[1]/a/b") 
	WebElement menLink;
	
	@FindBy(xpath="html/body/div[4]/header/section[3]/div/nav/ul/li[1]/a/b")
	WebElement womenLink;
	
	@FindBy(xpath="html/body/div[4]/header/section[3]/div/nav/ul/li[1]/a/b")
	WebElement shoesLink;
	
	public void verifyHomePageTitle() {
		System.out.println(dr.getTitle().contains("online shopping in Bangladesh for men and women : tangail saree | Brand watch | Brand Shoes"));
	}
	public MenPage clickMenPage() {
		menLink.click();
		return new MenPage(dr);
	}
	public WomenPage clickWomenPage() {
		womenLink.click();
		return new WomenPage(dr);
	}
	public ShoesPage clickShoes() {
		shoesLink.click();
		return new ShoesPage(dr);
	}
}
