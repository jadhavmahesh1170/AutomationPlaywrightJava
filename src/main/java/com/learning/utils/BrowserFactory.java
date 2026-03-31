package com.learning.utils;

import java.util.Arrays;
import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BrowserFactory {
	private static ThreadLocal<Playwright> playwrightThread = new ThreadLocal<>();
	private static ThreadLocal<Browser> browserThread = new ThreadLocal<>();
	private static ThreadLocal<BrowserContext> contextThread = new ThreadLocal<>();
	private static ThreadLocal<Page> pageThread = new ThreadLocal<>();
	
	List<String> arguments = Arrays.asList(
		    "--disable-blink-features=AutomationControlled",
		    "--no-sandbox",
		    "--disable-dev-shm-usage"
		);
	
	public Page initBrowser() {
		
		String browserName = ConfigReader.get("browser").toLowerCase();
		boolean isHeadless = Boolean.parseBoolean(ConfigReader.get("headless"));
		playwrightThread.set(Playwright.create());
		
		switch(browserName) {
		case("chrome"):
			browserThread.set(playwrightThread.get().chromium()
					.launch(new BrowserType.LaunchOptions().setHeadless(isHeadless).setChannel("chrome").setArgs(arguments).setSlowMo(1000)));
			break;
		case("edge"):
			browserThread.set(playwrightThread.get().chromium()
					.launch(new BrowserType.LaunchOptions().setHeadless(isHeadless).setChannel("msedge").setArgs(arguments).setSlowMo(1000)));
			break;
		case("msedge"):
			browserThread.set(playwrightThread.get().chromium()
					.launch(new BrowserType.LaunchOptions().setHeadless(isHeadless).setChannel("msedge").setArgs(arguments).setSlowMo(1000)));
			break;
		case("chromium"):
			browserThread.set(playwrightThread.get().chromium()
					.launch(new BrowserType.LaunchOptions().setHeadless(isHeadless).setSlowMo(1000)));
			break;
		case("firefox"):
			browserThread.set(playwrightThread.get().firefox()
					.launch(new BrowserType.LaunchOptions().setHeadless(isHeadless).setSlowMo(1000)));
			break;
		case("webkit"):
			browserThread.set(playwrightThread.get().webkit()
					.launch(new BrowserType.LaunchOptions().setHeadless(isHeadless).setSlowMo(1000)));
			break;
		default:
			browserThread.set(playwrightThread.get().chromium()
					.launch(new BrowserType.LaunchOptions().setHeadless(isHeadless).setSlowMo(1000)));
			break;
		}
		contextThread.set(browserThread.get().newContext());
		pageThread.set(contextThread.get().newPage());
		getPage().setDefaultNavigationTimeout(Integer.parseInt(ConfigReader.get("navigation_timeout")));
		getPage().setDefaultTimeout(Integer.parseInt(ConfigReader.get("action_timeout")));
		
		return getPage();
		
	}
	
	// Getters for ThreadLocal variables
    public static Playwright getPlaywright() { return playwrightThread.get(); }
    public static Browser getBrowser() { return browserThread.get(); }
    public static BrowserContext getContext() { return contextThread.get(); }
    public static Page getPage() { return pageThread.get(); }
    
    public static void quitBrowser() {
    	try {
    	if (getPage() != null && !getPage().isClosed()) {
			getPage().close();
		if(getContext() !=null ) getContext().close();
		
		if (getBrowser() != null && getBrowser().isConnected())
			getBrowser().close();
		if (getPlaywright() != null)
			getPlaywright().close();
		}
    	}catch(Exception e) {
    		System.out.println("Browser already closed or crashed: " + e.getMessage());
    	}
    	 // Important: Clean up threads to prevent memory leaks
		playwrightThread.remove();
		browserThread.remove();
		contextThread.remove();
		pageThread.remove();
    }

}
