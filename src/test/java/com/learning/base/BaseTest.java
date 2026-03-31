package com.learning.base;

import java.lang.reflect.Method;
import java.util.Base64;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.learning.utils.BrowserFactory;
import com.learning.utils.ExtentManager;
import com.microsoft.playwright.Page;

public class BaseTest {
	
	protected static ExtentReports extentReport;
	protected ExtentTest test;
	protected BrowserFactory browserFactory;
	protected Page page;

		@BeforeMethod
	public void setUp(Method method) {
		browserFactory = new BrowserFactory();
		this.page= browserFactory.initBrowser();
		test = extentReport.createTest(method.getName()); // 'method.getName()' automatically gives the test name to the
															// report
	}

	@AfterMethod
	public void tearDown(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE) {
			byte[] buffer = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));

			String base64Code = Base64.getEncoder().encodeToString(buffer);

			test.fail("Test failed... " + result.getThrowable(),
					MediaEntityBuilder.createScreenCaptureFromBase64String(base64Code).build());
		} else if (result.getStatus() == ITestResult.SUCCESS) {
			test.pass("Test passed");
		} else if (result.getStatus() == ITestResult.SKIP) {
			test.skip("Test skipped");
		}

		BrowserFactory.quitBrowser();
	}

	@BeforeSuite
	public void setupExtentReports() {
		extentReport = ExtentManager.getInstance();
	}

	@AfterSuite
	public void tearDownReport() {
		if (extentReport != null)
			extentReport.flush();
	}
}
