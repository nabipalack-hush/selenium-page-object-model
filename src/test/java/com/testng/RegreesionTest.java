package com.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class RegreesionTest extends AdvanceTestng
{
	WebDriver dr;
	@Parameters({"browser"})
	@Test(dataProviderClass=AdvanceTestng.class,dataProvider="data")
	public void openBrowser(String browser)
	{
		if(browser.equalsIgnoreCase("firefox"))
		{
			System.out.println("opened firefox");
			System.setProperty("webdriver.gecko.driver", "/Users/bittechconsulting/Downloads/geckodriver");
			dr=new FirefoxDriver();
			dr.get("http://www.facebook.com");
			dr.findElement(By.id("email")).sendKeys("dfg");
			dr.findElement(By.id("pass")).sendKeys("dfg");
			dr.quit();
		}
//		else if(browser.equalsIgnoreCase("chrome"))
//		{
//			System.out.println("opened chrome");
//			System.setProperty("webdriver.chrome.driver", "/Users/bittechconsulting/Downloads/chromedriver");
//			dr=new ChromeDriver();
//		}
	}
	@Parameters({"browser"})
	@Test
	public void openBrowser1(String browser)
	{
//		if(browser.equalsIgnoreCase("firefox"))
//		{
//			System.out.println("opened firefox");
//			System.setProperty("webdriver.gecko.driver", "/Users/bittechconsulting/Downloads/geckodriver");
//			dr=new FirefoxDriver();
//		}
		 if(browser.equalsIgnoreCase("chrome"))
		{
			System.out.println("opened chrome");
			System.setProperty("webdriver.chrome.driver", "/Users/bittechconsulting/Downloads/chromedriver");
			dr=new ChromeDriver();
		
		 dr.get("http://www.facebook.com");
			dr.findElement(By.id("email1")).sendKeys("dfg");
			dr.findElement(By.id("pass")).sendKeys("dfg");
			dr.quit();
		}
	}
	
	
	
	
	
	@Test(groups= {"web","api"})
	public void login()
	{
		System.out.println("test1");
	}
	@Test(groups= {"web","mobile"},dependsOnMethods="login")
	public void logout()
	{
		System.out.println("test2");
	}

}
