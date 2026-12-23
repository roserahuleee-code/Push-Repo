package com.pacck;

import com.microsoft.playwright.*;

public class DropDown {

    public static void main(String[] args) throws InterruptedException {

        Playwright playwright = null;
        Browser browser = null;

        try {

            // Launch Chrome browser
            playwright = Playwright.create();

            browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)
            );

            // Create page
            Page page = browser.newPage();

            // Open application
            page.navigate("http://brm.tremplintech.in/web_pages/login.aspx");

            // Wait for page loading
            page.waitForTimeout(7000);

            // Enter username
            page.locator("//input[@id='txt_unam']").fill("sylix");

            // Enter password
            page.locator("//input[@id='txt_pass']").fill("admin");

            // Click Login button
            page.locator("//*[@id='Button3']").click();

            // Click Customer menu
            page.locator("//*[@id='hmenu']/ul/li[2]/a").click();

            // Select dropdown using value
            Locator state = page.locator(
                "select[name='ctl00$ContentPlaceHolder1$ddl_state']"
            );

            // Select by index
            // state.selectOption(new SelectOption().setIndex(7));

            // Select by visible text
            // state.selectOption(new SelectOption().setLabel("Tamil Nadu"));

            // Select by value
            state.selectOption("Jammu & Kashmir");

            // Wait for 7 seconds
            page.waitForTimeout(7000);

            System.out.println("Dropdown selected successfully!");

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            // Close browser
            if (browser != null) {
                browser.close();
            }

            // Close Playwright
            if (playwright != null) {
                playwright.close();
            }
        }
    }
}