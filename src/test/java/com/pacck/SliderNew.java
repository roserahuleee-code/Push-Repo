package com.pacck;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class SliderNew {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
            );

            Page page = browser.newPage();

            page.navigate("https://jqueryui.com/slider/");

            // Access iframe
            Locator slider = page.frameLocator(".demo-frame")//class name
                                  .locator("#slider span");//css selector

            page.waitForTimeout(3000);
          
            
           // #slider >span
            // Focus on slider
            slider.focus();

            // Increase slider value
            for (int i = 0; i < 50; i++) {
                page.keyboard().press("ArrowRight");
            }

            page.waitForTimeout(3000);

            browser.close();
        }
    }

	}

