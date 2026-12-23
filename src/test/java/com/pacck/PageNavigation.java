package com.pacck;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PageNavigation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

            Page page = browser.newPage();


            // Navigate to a URL

            page.navigate("https://www.facebook.com/");

            page.waitForTimeout(10000);

            

            page.navigate("https://www.flipkart.com/");

            page.waitForTimeout(10000);

            

            page.navigate("https://www.amazon.com/");

            page.waitForTimeout(10000);

            

            page.goBack();

            page.waitForTimeout(10000);

            

            page.goBack();

            page.waitForTimeout(10000);

            

            page.goForward();

            page.waitForTimeout(10000);

            

            page.goForward();

            page.waitForTimeout(10000);

       }

    }

	}
