package com.bit.test;

import java.io.IOException;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class BaseTest {
	
	public WebDriver dr;
	
	@Before
	public void start() throws IOException
	{
		//To run from command line
		//mvn test -Dbrowser=Chrome -DrunMode=remote
		
		String x = System.getProperty("browser");
		String y = System.getProperty("runMode");
		
		if(x.equals("Firefox"))
		{
			if(y.equals("local")) {
				System.setProperty("webdriver.gecko.driver", "/Users/bittechconsulting/Downloads/geckodriver");
				dr=new FirefoxDriver();
			}
			else if(y.equals("remote")){
				System.out.println("Ran the test remotely");
			}
		}
		else if(x.equals("Chrome"))
		{
			if(y.equals("local")) {
				System.setProperty("webdriver.chrome.driver", "/Users/bittechconsulting/Downloads/chromedriver");
				dr=new ChromeDriver();
			}
			else if(y.equals("remote")){
				System.out.println("Ran the test remotely");
			}
		}
		else if(x.equals("IE"))
		{
			if(y.equals("local")) {
				System.setProperty("webdriver.ie.driver", "/Users/bittechconsulting/Downloads/IEDriverServer");
				dr=new InternetExplorerDriver();
			}
			else if(y.equals("remote")){
				System.out.println("Ran the test remotely");
			}
		}
		else {
			System.setProperty("webdriver.gecko.driver", "/Users/bittechconsulting/Downloads/geckodriver");
			dr = new FirefoxDriver();
		}
		dr.get("http://www.eshopper24.com");
	}

	@After
	public void end() throws InterruptedException {
		Thread.sleep(5000);
		dr.quit();
	}

}
