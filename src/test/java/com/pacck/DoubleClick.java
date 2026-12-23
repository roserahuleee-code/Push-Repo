package com.pacck;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class DoubleClick {

	public static void main(String[] args) {
		try (Playwright playwright = Playwright.create()){
			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			 Page page = browser.newPage();
			 
			 page.navigate("https://testautomationpractice.blogspot.com/");
			 page.waitForTimeout(5000);
			 page.mouse().wheel(0, 1200);
			 page.waitForTimeout(5000);
			 page.locator("//button[@ondblclick='myFunction1()']").dblclick();
			 page.waitForTimeout(10000);
		}
	}

}
