package com.learning.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

	private static ExtentReports extentReports;
	private static ExtentSparkReporter sparkReporter;

	public static ExtentReports getInstance() {
		// Create a unique timestamp: e.g., 2026-03-18_22-50-15
		String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
		String fileName = "target/Reports/TestReport_" + timestamp + ".html";
		sparkReporter = new ExtentSparkReporter(fileName);
		// Customizing Report Look
		sparkReporter.config().setTheme(Theme.STANDARD);
		sparkReporter.config().setDocumentTitle("Automation Report - " + timestamp);
		sparkReporter.config().setReportName("Execution Results");
				
		extentReports = new ExtentReports();
		extentReports.attachReporter(sparkReporter);
		return extentReports;

	}

}
