package com.learning.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {
	
	private final Page loginPage;
	
	private final Locator usernameTextbox;
	private final Locator passwordTextbox;
	private final Locator loginButton;
	
	public LoginPage(Page page) {
		this.loginPage = page;
		this.usernameTextbox = loginPage.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username"));
		this.passwordTextbox = loginPage.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password"));
		this.loginButton = loginPage.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
	}
	
	public DashboardPage login(String username, String password) {
		usernameTextbox.fill(username);
		passwordTextbox.fill(password);
		loginButton.click();
		return new DashboardPage(loginPage);
	}
	
	public LoginPage navigate(String url) {
		 loginPage.navigate(url);
		 return this;
	}
}
