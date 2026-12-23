package com.pacck;

import java.util.Arrays;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class scrolldown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
            		new BrowserType.LaunchOptions().setHeadless(false)
            		.setArgs(Arrays.asList("--start-maximized")));
            
            BrowserContext context = browser.newContext(
                    new Browser.NewContextOptions()
                        .setViewportSize(null) // Disable default viewport
                );
            Page page = context.newPage();
            page.navigate("http://demo.guru99.com/test/guru99home/"); // Replace with a URL that has hover elements

            page.mouse().wheel(0, 2000);
            
            page.waitForTimeout(10000);
            
            page.mouse().wheel(0, -1500);
            
            page.waitForTimeout(10000);
        }
    }

	}

