package com.pacck;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class FileUpload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try (Playwright playwright = Playwright.create()){
			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			 Page page = browser.newPage();
			
			page.navigate("http://demo.guru99.com/test/upload/");
			page.waitForTimeout(10000);
			
			page.locator("//*[@id=\"uploadfile_0\"]").setInputFiles(Paths.get("C:\\Users\\hanna\\EPAM SRE DevOps Client Interview Prep.pdf"));
			page.waitForTimeout(10000);
			
			page.locator("//*[@id=\"terms\"]").click();
			page.waitForTimeout(10000);
			
			page.locator("//*[@id=\"submitbutton\"]").click();
			page.waitForTimeout(10000);
			
		
			
				
			}
		}

	}
