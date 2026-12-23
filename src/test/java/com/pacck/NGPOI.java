package com.pacck;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import jxl.read.biff.BiffException;

public class NGPOI {
	Page page;
	String XLpath = "C:\\Users\\hanna\\OneDrive\\Desktop\\POI Excel Sheet.xlsx";

	@Test(priority = 2)
	public void fvalid() throws BiffException, IOException {
		File src = new File(XLpath);
		FileInputStream finput = new FileInputStream(src);
		XSSFWorkbook workbook = new XSSFWorkbook(finput);
		XSSFSheet sheet = workbook.getSheetAt(0);
		Cell cell;
		for (int i = 1; i <4; i++) {//1,2,3
			cell = sheet.getRow(i).getCell(0);
			page.locator("//*[@id=\"txt_unam\"]").fill(cell.getStringCellValue());
			page.waitForTimeout(2000);
			cell = sheet.getRow(i).getCell(1);
			page.locator("//*[@id=\"txt_pass\"]").fill(cell.getStringCellValue());
			page.waitForTimeout(2000);
			page.locator("//*[@id=\"Button3\"]").click();
			page.waitForTimeout(5000);
			page.locator("//*[@id=\"LinkButton1\"]").click();
			page.waitForTimeout(5000);

		}

	}

	@Test(priority = 1)
	void finvalid() throws BiffException, IOException {
		File src = new File(XLpath);
		FileInputStream finput = new FileInputStream(src);
		XSSFWorkbook workbook = new XSSFWorkbook(finput);
		XSSFSheet sheet = workbook.getSheetAt(0);
		Cell cell;
		for (int i = 4; i <7; i++) {//4,5,6
			cell = sheet.getRow(i).getCell(0);
			page.locator("//*[@id=\"txt_unam\"]").fill(cell.getStringCellValue());
			page.waitForTimeout(2000);
			cell = sheet.getRow(i).getCell(1);
			page.locator("//*[@id=\"txt_pass\"]").fill(cell.getStringCellValue());
			page.waitForTimeout(2000);
			page.locator("//*[@id=\"Button3\"]").click();
			page.waitForTimeout(5000);
			
			page.waitForTimeout(5000);

		}

	}

	@Test(priority = 3)
	void fillegal() throws BiffException, IOException {
		File src = new File(XLpath);
		FileInputStream finput = new FileInputStream(src);
		XSSFWorkbook workbook = new XSSFWorkbook(finput);
		XSSFSheet sheet = workbook.getSheetAt(0);
		Cell cell;
		for (int i = 7; i <10; i++) {//7,8,9
			cell = sheet.getRow(i).getCell(0);
			page.locator("//*[@id=\"txt_unam\"]").fill(cell.getStringCellValue());
			page.waitForTimeout(2000);
			cell = sheet.getRow(i).getCell(1);
			page.locator("//*[@id=\"txt_pass\"]").fill(cell.getStringCellValue());
			page.waitForTimeout(2000);
			page.locator("//*[@id=\"Button3\"]").click();
			page.waitForTimeout(5000);
			
			page.waitForTimeout(5000);

		}

	}

	@Test(priority = 4)
	void fnull() throws BiffException, IOException {
		File src = new File(XLpath);
		FileInputStream finput = new FileInputStream(src);
		XSSFWorkbook workbook = new XSSFWorkbook(finput);
		XSSFSheet sheet = workbook.getSheetAt(0);
		Cell cell;
		for (int i = 10; i <13; i++) {//10,11,12
			cell = sheet.getRow(i).getCell(0);
			page.locator("//*[@id=\"txt_unam\"]").fill(cell.getStringCellValue());
			page.waitForTimeout(2000);
			cell = sheet.getRow(i).getCell(1);
			page.locator("//*[@id=\"txt_pass\"]").fill(cell.getStringCellValue());
			page.waitForTimeout(2000);
			page.locator("//*[@id=\"Button3\"]").click();
			page.waitForTimeout(5000);
			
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
