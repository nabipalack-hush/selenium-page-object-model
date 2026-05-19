package com.testng;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.BeforeClass;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class AdvanceTestng {

	@Test(groups = "web", dataProvider = "data")
	public void test6(Integer n, String s) {
	}

	@BeforeMethod
	public void beforeMethod() {
	}

	@AfterMethod
	public void afterMethod(ITestResult r) {
		System.out.println("aftermethods");
		if (r.getStatus() == ITestResult.FAILURE) {
			System.out.println("takescreenshot");
		} else if (r.getStatus() == ITestResult.SKIP) {
			System.out.println(r.getMethod() + " failed");
		} else if (r.getStatus() == ITestResult.SUCCESS) {
			System.out.println(r.getMethod() + " passed");
		}
	}

	@DataProvider(name = "data")
	public Object[][] dp() {
		return new Object[][] { new Object[] { 1, "a" }, new Object[] { 2, "b" }, };
	}

	@BeforeClass
	public void beforeClass() {
	}

	@AfterClass
	public void afterClass() {
	}

	@BeforeTest
	public void beforeTest() {
	}

	@AfterTest
	public void afterTest() {
	}

	@BeforeSuite
	public void beforeSuite() {
	}

	@AfterSuite
	public void afterSuite() {
	}

}
