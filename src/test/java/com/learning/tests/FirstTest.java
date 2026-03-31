package com.learning.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.learning.base.BaseTest;

public class FirstTest extends BaseTest {

	@Test
	public void verifyPageTitleFail() {
		page.navigate("https://google.com");
		test.info("Navigated to Google homepage");
		Assert.assertEquals(page.title(), "Google123");
	}
	
	@Test
	public void verifyPageTitleSuccess() {
		page.navigate("https://google.com");
		test.info("Navigated to Google homepage");
		Assert.assertEquals(page.title(), "Google");
	}
}
