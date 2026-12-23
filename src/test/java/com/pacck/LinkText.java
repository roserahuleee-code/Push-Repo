package com.pacck;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LinkText {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
            );

            BrowserContext context = browser.newContext();
            Page page = context.newPage();

            page.navigate("http://demo.guru99.com/test/link.html");

            page.waitForTimeout(5000);

            // Locate all links containing the text "click here"
            Locator link = page.getByText("click here");

            // Select the first element (index 0)
            Locator firstLink = link.nth(0);
            firstLink.click();

            page.waitForTimeout(5000);

            // Navigate back
            page.goBack();

            page.waitForTimeout(5000);

            // Select the second element (index 1)
            Locator secondLink = link.nth(1);
            secondLink.click();

            page.waitForTimeout(5000);

            // Navigate back
            page.goBack();

            page.waitForTimeout(5000);

            browser.close();
        }

	}

}
