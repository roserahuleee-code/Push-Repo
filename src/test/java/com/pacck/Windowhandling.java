package com.pacck;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;


public class Windowhandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        // creating a BrowserContext
        BrowserContext browserContext1 = browser.newContext();
 
        Page page1 = browserContext1.newPage();
 
        // Navigating to the URL
        page1.navigate("https://testkru.com/Elements/TextFields");
        
        page1.waitForTimeout(5000);
        System.out.println("Title of current window: " + page1.title());
 
        // Creating a new BrowserContext
        BrowserContext browserContext2 = browser.newContext();
 
        // Navigating to the new URL
        Page page2 = browserContext2.newPage();
        
        page2.waitForTimeout(5000);
        page2.navigate("https://testkru.com/Elements/Buttons");
 
        System.out.println("Title of new window: " + page2.title());
 
        page2.waitForTimeout(10000);
        // closing the instances
        browser.close();
        playwright.close();
 
    }
	}
