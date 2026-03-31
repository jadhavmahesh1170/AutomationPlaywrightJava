package com.learning.tests;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.learning.base.BaseTest;
import com.learning.pages.LoginPage;
import com.learning.utils.ConfigReader;

public class LoginTest extends BaseTest {
	
	@Test
	public void verifyPageTitle() {
		page.navigate(ConfigReader.get("url"));
		test.info("Navigated to url: "+ConfigReader.get("url"));
		Assert.assertEquals(page.title(), "OrangeHRM");
	}
	
	@Test
	public void verifyLogin() {
		LoginPage loginPage = new LoginPage(page);
		loginPage.navigate(ConfigReader.get("url"));
		test.info("Navigated to "+ConfigReader.get("url"));
		boolean isVisible = loginPage.login(ConfigReader.get("username"), ConfigReader.get("password")).dashboardPageVisible();
		test.info("Login to HRM system with "+ConfigReader.get("username"));
		assertTrue(isVisible, "Dashboard page is not visible");
		
	}
}
