package com.testng;

import org.testng.annotations.Test;

public class IntegrationTest
{
	@Test(groups= {"mobile","api"},priority=1,alwaysRun=true)
	public void test3()
	{
		System.out.println("test3");
	}
 @Test(groups= {"web","mobile"},dataProviderClass=AdvanceTestng.class,dataProvider = "data")
	  public void test4(Integer n, String s) 
 {
	 System.out.println(n+s);
	  }

}
