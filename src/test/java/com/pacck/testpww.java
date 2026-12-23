package com.pacck;

import com.microsoft.playwright.*;

public class testpww {

	public static void main(String[] args) {
		try (Playwright playwright = Playwright.create()) {

		    Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		    BrowserContext context = browser.newContext();

		    Page page = context.newPage();

		    page.navigate("http://brm.tremplintech.in/web_pages/login.aspx");
		    
		    page.waitForTimeout(5000);
		    
		    page.locator("//*[@id=\"txt_unam\"]").fill("sylix");
		    
		    page.waitForTimeout(5000);
		    
		    page.locator("//*[@id=\"txt_pass\"]").fill("admin");
		    
		    page.waitForTimeout(5000);
		    
		    page.locator("//*[@id=\"Button3\"]").click();
		    
		    page.waitForTimeout(5000);
		}
	}
}


		    
				