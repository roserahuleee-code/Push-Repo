package com.pacck;

import com.microsoft.playwright.*;

public class AlertPW {

    public static void main(String[] args) {

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
            );

            Page page = browser.newPage();

            page.navigate("https://the-internet.herokuapp.com/javascript_alerts");

            // Handle alert
            page.onDialog(dialog -> {
                System.out.println("Alert message: " + dialog.message());
                dialog.accept();
            });

            // Click JavaScript Alert button
            page.locator("button[onclick='jsAlert()']").click();
            page.waitForTimeout(10000);
          
            browser.close();
        }
    }
}


