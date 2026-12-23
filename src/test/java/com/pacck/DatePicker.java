package com.pacck;

import java.util.Arrays;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class DatePicker {

    public static void main(String[] args) {

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                    .setHeadless(false)
                    .setArgs(Arrays.asList("--start-maximized"))
            );

            BrowserContext context = browser.newContext(
                new Browser.NewContextOptions().setViewportSize(null)
            );

            Page page = context.newPage();

            page.navigate(
                "https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php"
            );

            // Enter Date of Birth
            page.locator("#dob").fill("1998-02-10");

            // Wait for the page to process
            page.waitForTimeout(3000);

            // Remaining form interactions
            page.locator(
                "//*[@id='practiceForm']/div[3]/div/div/div[2]/input"
            ).click();

            page.locator(
                "//*[@id='practiceForm']/div[7]/div/div/div[3]/input"
            ).click();

            page.waitForTimeout(5000);

            browser.close();
        }
    }
}