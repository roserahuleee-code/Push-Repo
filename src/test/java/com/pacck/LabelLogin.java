package com.pacck;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LabelLogin {

	public static void main(String[] args) {

		try (Playwright playwright = Playwright.create()) {

			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

			BrowserContext context = browser.newContext();

			Page page = context.newPage();

			page.navigate("https://demo.smart-hospital.in/");

            // Mouse hover on an element
            page.locator("//a[@href='javascript:void(0)']").hover();
            page.waitForTimeout(8000);
           
            page.locator("//strong[text()='Contact Us']").click();
            
            page.waitForTimeout(8000);
            
            page.mouse().wheel(0, 400);//scroll down
            
            page.waitForTimeout(8000);
            
            // Fill in the username field using a data-test locator
           
			// page.locator("//*[@id=\"name\"]").fill("mohan");
			page.getByLabel("Name").fill("mohan");

			// Fill in the password field

			// page.locator("//*[@id="email"]").fill("mohan@gnail.com");
			page.getByLabel("Email").fill("mohan@gmail.com");

			page.waitForTimeout(5000);
			page.getByPlaceholder("Enter Subject").fill("adfsasdk asldfk asfdlk");

			page.waitForTimeout(5000);
			page.getByPlaceholder("Enter Your Description").fill("ladsk;fsd as;ldf;lsadfjir;asjdf asfd;lfsd");

			page.waitForTimeout(10000);

		}
	}
}