package com.pacck;

import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

public class NGDDDiffXL {
	Page page;
	
	String pathV = "C:\\Users\\DELL\\Desktop\\DDXLValid.xls";
	String pathIN = "C:\\Users\\DELL\\Desktop\\DDXLInvalid.xls";
	String pathILL = "C:\\Users\\DELL\\Desktop\\DDXLIllegal.xls";
	String pathN = "C:\\Users\\DELL\\Desktop\\DDXLNull.xls";

	@Test(priority = 2)
	public void fvalid() throws BiffException, IOException {
		FileInputStream f = new FileInputStream(pathV);
		Workbook b = Workbook.getWorkbook(f);
		Sheet s = b.getSheet(0);
		int rowcount =s.getRows();
		for (int i = 1; i < rowcount; i++) {// 1,2,3--loop control
			String username = s.getCell(0, i).getContents();
			String password = s.getCell(1, i).getContents();
			page.locator("//*[@id=\"txt_unam\"]").fill(username);
			page.locator("//*[@id=\"txt_pass\"]").fill(password);
			page.locator("//*[@id=\"Button3\"]").click();
			page.waitForTimeout(5000);
			page.locator("//*[@id=\"LinkButton1\"]").click();

		}

	}

	@Test(priority = 1)
	void finvalid() throws BiffException, IOException {
		FileInputStream f = new FileInputStream(pathIN);
		Workbook b = Workbook.getWorkbook(f);
		Sheet s = b.getSheet(1);
		int rowcount =s.getRows();
		for (int i = 1; i < rowcount; i++) {// 4,5,6
			String username = s.getCell(0, i).getContents();
			String password = s.getCell(1, i).getContents();

			page.locator("//*[@id=\"txt_unam\"]").fill(username);
			page.locator("//*[@id=\"txt_pass\"]").fill(password);
			page.locator("//*[@id=\"Button3\"]").click();
			page.waitForTimeout(5000);
			page.onceDialog(dialog -> {
				dialog.accept(); // Clicks 'Ok'
			});
			page.waitForTimeout(5000);
		}

	}

	@Test(priority = 3)
	void fillegal() throws BiffException, IOException {
		FileInputStream f = new FileInputStream(pathILL);
		Workbook b = Workbook.getWorkbook(f);
		Sheet s = b.getSheet(2);
		int rowcount =s.getRows();
		for (int i = 1; i < rowcount; i++) {// 7,8,9
			String username = s.getCell(0, i).getContents();
			String password = s.getCell(1, i).getContents();

			page.locator("//*[@id=\"txt_unam\"]").fill(username);
			page.locator("//*[@id=\"txt_pass\"]").fill(password);
			page.locator("//*[@id=\"Button3\"]").click();
			page.waitForTimeout(5000);
			page.onceDialog(dialog -> {
				dialog.accept(); // Clicks 'Ok'
			});
			page.waitForTimeout(5000);
		}

	}

	@Test(priority=4)
	void fnull() throws BiffException, IOException {
		FileInputStream f = new FileInputStream(pathN);
		Workbook b = Workbook.getWorkbook(f);
		Sheet s = b.getSheet(3);
		int rowcount = s.getRows();
		for (int i = 1; i < rowcount; i++) {// 10,11,12
			String username = s.getCell(0, i).getContents();
			String password = s.getCell(1, i).getContents();

			page.locator("//*[@id=\"txt_unam\"]").fill(username);
			page.locator("//*[@id=\"txt_pass\"]").fill(password);
			page.locator("//*[@id=\"Button3\"]").click();
			page.waitForTimeout(5000);
			page.onceDialog(dialog -> {
				dialog.accept(); // Clicks 'Ok'
			});
			page.waitForTimeout(5000);
		}

	}

	@BeforeClass
	public void beforeClass() {
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		BrowserContext context = browser.newContext();
		page = context.newPage();
		page.navigate("http://brm.tremplintech.in/web_pages/login.aspx");
		page.waitForTimeout(5000);
	}

	@AfterClass
	public void afterClass() {
		page.waitForTimeout(5000);
		page.close();
	}

}
