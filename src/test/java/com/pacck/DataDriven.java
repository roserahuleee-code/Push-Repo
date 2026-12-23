package com.pacck;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

import java.io.FileInputStream;
import java.io.IOException;

import com.microsoft.playwright.*;

public class DataDriven {

	public static void main(String[] args) throws BiffException, IOException   {
	
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		BrowserContext context = browser.newContext();
		Page page = context.newPage();
		page.navigate("http://brm.tremplintech.in/web_pages/login.aspx");
		page.waitForTimeout(10000);
		
		//JXL or POI
		// take file-> get workbook->mention sheet->track row-->Read Cell value		
		FileInputStream f= new FileInputStream("C:\\Users\\hanna\\Downloads\\Workbook.xls");
		Workbook b=Workbook.getWorkbook(f);
		Sheet s = b.getSheet(0);
		int rowcount =s.getRows();//to show how many rows filled with data
		
		for(int i=1; i<rowcount; i++){//16
			
			String username= s.getCell(0, i).getContents();
			String password=s.getCell(1, i).getContents();
			
			page.locator("//*[@id=\"txt_unam\"]").fill(username);
			page.locator("//*[@id=\"txt_pass\"]").fill(password);
			page.waitForTimeout(5000);
			page.locator("//*[@id=\"Button3\"]").click();
			page.waitForTimeout(5000);
			page.locator("//*[@id=\"LinkButton1\"]").click();
			page.waitForTimeout(5000);
					
			}
	
}
}

