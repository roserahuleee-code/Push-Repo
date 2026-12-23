package com.pacck;

import com.microsoft.playwright.*;

public class AlertNew {

    public static void main(String[] args) {

        try (Playwright playwright = Playwright.create()) {

            // Launch Chrome browser
            Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                    .setHeadless(false)
                    .setSlowMo(500)
            );

            // Create browser context
            BrowserContext context = browser.newContext();

            // Open new page
            Page page = context.newPage();

            // Navigate to login page
            page.navigate("http://brm.tremplintech.in/web_pages/login.aspx");

            // Enter username
            page.locator("#txt_unam").fill("sylix");

            // Enter password
            page.locator("#txt_pass").fill("admi");
            
         // Handle alert dialog if it appears
            page.onDialog(dialog -> {
                System.out.println("Alert message: " + dialog.message());
                dialog.accept();
            });

            // Click login button
            page.locator("#Button3").click();

            
            // Wait for login processing
            page.waitForTimeout(5000);

            
            // Keep browser open for 10 seconds
            page.waitForTimeout(10000);

            // Close browser
            browser.close();

        }
    }
}
