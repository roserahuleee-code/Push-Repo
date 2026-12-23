package com.pacck;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.MouseButton;

public class RightClickNew {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
            );

            Page page = browser.newPage();

            page.navigate("https://swisnl.github.io/jQuery-contextMenu/demo.html");
            page.waitForTimeout(8000);

            // Right-click on the button
            page.locator(".context-menu-one").click(
                new Locator.ClickOptions()
                    .setButton(MouseButton.RIGHT)
            );

            // Wait to observe the context menu
            page.waitForTimeout(8000);
            
            
             
           // page.locator("/html/body/ul/li[4]/span").click();
            page.locator("//span[normalize-space()='Paste']").click();

            // Keep the browser open for a few seconds to see the result
            page.waitForTimeout(8000);
            

           
        }
    }

	}
