package com.pacck;

import java.util.Arrays;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class DragDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false).setArgs(Arrays.asList("--start-maximized")));

            Page page = browser.newPage();
            
            page.navigate("https://commitquality.com/practice-drag-and-drop");
            page.waitForTimeout(10000);
            
            Locator draggable = page.locator("//div[@id='small-box']");
            Locator droppable = page.locator("//div[@data-testid='large-box']");
            
            draggable.dragTo(droppable);
            page.waitForTimeout(10000);

		
}
	}
	}
