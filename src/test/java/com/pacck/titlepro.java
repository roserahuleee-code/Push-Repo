package com.pacck;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import java.util.regex.Pattern;

public class titlepro {

    public static void main(String[] args) {

        
try (Playwright playwright = Playwright.create()) {

    Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

    BrowserContext context = browser.newContext();

    Page page = context.newPage();

    page.navigate("https://www.flipkart.com/");

    // Retrieve and print the title
    String title = page.title();
    System.out.println("Page Title: " + title);
    page.waitForTimeout(5000);
    
 // Assert that the title contains specific text (using a Regex Pattern)
    assertThat(page).hasTitle(Pattern.compile("Online Shopping Site"));
    page.waitForTimeout(5000);

    // Assert an exact match (using a String)
    assertThat(page).hasTitle("Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!");
    page.waitForTimeout(5000);

  
		}
    }
}