package com.pacck;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class MouseHover {

	public static void main(String[] args) {

		try (Playwright playwright = Playwright.create()) {

			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

			BrowserContext context = browser.newContext();

			Page page = context.newPage();

			page.navigate("https://demo.smart-hospital.in/");

            // Mouse hover on an element
            page.locator("//*[@id=\"siteHdr\"]/div/nav/div[9]/a").hover();
            page.waitForTimeout(8000);
           
            page.locator("//strong[normalize-space()='Contact Us']").click();
            
            page.waitForTimeout(8000);

}
}
}