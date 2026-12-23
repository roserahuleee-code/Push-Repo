package com.pacck;

import org.testng.annotations.Test;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;

import com.microsoft.playwright.*;

public class BRMTest {
  Page page;
  
  //before----test----after
  
  @Test(priority=-3)  
  public void fv() {
	    page.locator("//*[@id=\"txt_unam\"]").fill("sylix"); 
	    page.locator("//*[@id=\"txt_pass\"]").fill("admin");
	    page.waitForTimeout(3000);
	    page.locator("//*[@id=\"Button3\"]").click();
	    page.waitForTimeout(5000);
	    page.locator("//*[@id=\"LinkButton1\"]").click();  
	    page.waitForTimeout(5000);
	  
  }
  @Test(priority=1)  
  public void fin() {
	    page.locator("//*[@id=\"txt_unam\"]").fill("sy876"); 
	    page.locator("//*[@id=\"txt_pass\"]").fill("34min");
	    page.waitForTimeout(3000);
	    
	    page.locator("//*[@id=\"Button3\"]").click();
	    page.waitForTimeout(5000);
	   
	    
	  
  }
  @Test(alwaysRun=true)  
  public void fill() {
	    page.locator("//*[@id=\"txt_unam\"]").fill("$ylix"); 
	    page.locator("//*[@id=\"txt_pass\"]").fill("@dmin");
	    page.waitForTimeout(3000);
	    
	    page.locator("//*[@id=\"Button3\"]").click();
	    page.waitForTimeout(5000);
	  
  }
  @Test(enabled=true)  
  public void fn() {
	    page.locator("//*[@id=\"txt_unam\"]").fill("	"); 
	    page.locator("//*[@id=\"txt_pass\"]").fill("	");
	    page.waitForTimeout(3000);
	   
	    page.locator("//*[@id=\"Button3\"]").click();
	    page.waitForTimeout(5000);
	  
  }
  @BeforeMethod//open the application
  public void beforeClass() {
	  		Playwright playwright = Playwright.create();
		    Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		    BrowserContext context = browser.newContext();
		    page = context.newPage();
		    page.navigate("http://brm.tremplintech.in/web_pages/login.aspx");
  
  }

  @AfterMethod//close the application
  public void afterClass() {
	  
	  page.close();
	  
  }

}



