package com.bit.test;

import org.junit.Test;

import com.bit.support.CheckOutPage;
import com.bit.support.HomePage;
import com.bit.support.MenPage;
import com.bit.support.ProductDetailsPage;
import com.bit.support.ShoesPage;
import com.bit.support.TShirtPage;
import com.bit.support.WomenPage;

public class SmokeTest extends BaseTest
{
	MenPage mp;
	WomenPage wp;
	ShoesPage sp;
	TShirtPage tp;
	ProductDetailsPage pdp;
	CheckOutPage cp;
	@Test
	public void test1()
	{
		System.out.println("Test 1 executed");
		
		HomePage homePage = new HomePage(dr);
		homePage.verifyHomePageTitle();
		mp=homePage.clickMenPage().get();
		tp=mp.clickOnTshirt();
		pdp=tp.clickOnAnyProduct();
		pdp.verifyPrice();
		pdp.selectcolor();
		pdp.selectSize();
		pdp.clickAddCart();
		cp=pdp.clickViewCart();
		cp.increaseQuantity("2");
		
	}
	@Test
	public void test1()
	{
		System.out.println("Test 1 executed");
		
		HomePage homePage = new HomePage(dr);
		homePage.verifyHomePageTitle();
		mp=homePage.clickMenPage();
		tp=mp.clickOnTshirt();
		pdp=tp.clickOnAnyProduct();
		pdp.verifyPrice();
		pdp.selectcolor();
		pdp.selectSize();
		pdp.clickAddCart();
		cp=pdp.clickViewCart();
		cp.increaseQuantity("5");
		
	}
	@Test
	public void test12()
	{
		System.out.println("Test 1 executed");
		
		HomePage homePage = new HomePage(dr);
		homePage.verifyHomePageTitle();
		wp=homePage.clickWomenPage()
		
		
	}
	@Test
	public void test14()
	{
		System.out.println("Test 1 executed");
		
		HomePage homePage = new HomePage(dr);
		homePage.verifyHomePageTitle();
		sp=homePage.clickShoes()
		
		
	}

}
