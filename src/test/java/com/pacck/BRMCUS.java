package com.pacck;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BRMCUS {
	Page page;//global declaration
  @Test(priority=0)
  public void fv() {//1
	  
	  
	  page.locator("//*[@id=\"hmenu\"]/ul/li[2]/a").click();//customer management click
	  
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_compname\"]").fill("Imats");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_addr\"]").fill("rs puram");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_city\"]").fill("coimbatore");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_cntdsgn\"]").fill("tester");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_compph\"]").fill("9600236144");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_compmbl\"]").fill("256481");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_compemail\"]").fill("roseramee@gmail.com");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_fax\"]").fill("fax 2333");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_cntname\"]").fill("ram");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_cmts\"]").fill("comments added");
	  page.locator("//*[@id=\"ContentPlaceHolder1_Button2\"]").click();
	  page.waitForTimeout(30000);
	  
	  
  }

  @Test(alwaysRun=true)
  public void fin() {//2
	  
	  
	  page.locator("//*[@id=\"hmenu\"]/ul/li[2]/a").click();//customer click
	  
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_compname\"]").fill("iit234");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_addr\"]").fill("ashok 4235");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_city\"]").fill("54353");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_cntdsgn\"]").fill("45745");
	  page.locator("//*[@id=\"ContentPlaceHolder1_Button2\"]").click();
	  
	  page.waitForTimeout(20000);
	  
	  
  }
  @Test(enabled=true)//3
  public void fill() {
	  
	  
	  page.locator("//*[@id=\"hmenu\"]/ul/li[2]/a").click();//customer click
	  
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_compname\"]").fill("#");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_addr\"]").fill("@ nager");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_city\"]").fill("#@#");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_cntdsgn\"]").fill("*****");
	  page.locator("//*[@id=\"ContentPlaceHolder1_Button2\"]").click();
	  page.onceDialog(dialog -> {
          dialog.accept(); 
      });
	  page.waitForTimeout(20000);
	  
	  
  }
  @Test(enabled=true)//4
  public void fn() {
	  
	  
	  page.locator("//*[@id=\"hmenu\"]/ul/li[2]/a").click();//customer click
	  
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_compname\"]").fill("	");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_addr\"]").fill("	");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_city\"]").fill("	");
	  page.locator("//*[@id=\"ContentPlaceHolder1_txt_cntdsgn\"]").fill("	");
	  page.locator("//*[@id=\"ContentPlaceHolder1_Button2\"]").click();
	  page.onceDialog(dialog -> {
          dialog.accept(); 
      });
	  page.waitForTimeout(20000);
	  
	  
  }
  @BeforeClass
  public void beforeSuite() {
	  Playwright playwright = Playwright.create();
	  Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
	  BrowserContext context = browser.newContext();
	  page = context.newPage();
	  page.navigate("http://brm.tremplintech.in/web_pages/login.aspx");
	  page.locator("//*[@id=\"txt_unam\"]").fill("sylix");
	  page.locator("//*[@id=\"txt_pass\"]").fill("admin");
	  page.locator("//*[@id=\"Button3\"]").click();
	  
	  
  }

  @AfterClass
  public void afterSuite() {
	  page.close();
  }

}

