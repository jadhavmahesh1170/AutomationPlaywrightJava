package com.learning.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class DashboardPage {
	
	private final Page dashboardPage;
	private final Locator profilePicture;
	
	public DashboardPage(Page page) {
		this.dashboardPage = page;
		this.profilePicture = dashboardPage.getByRole(AriaRole.BANNER).getByRole(AriaRole.IMG,
				new Locator.GetByRoleOptions().setName("profile picture"));
		}
	
	public boolean dashboardPageVisible() {
		profilePicture.waitFor();
		return profilePicture.isVisible();
	}
}
