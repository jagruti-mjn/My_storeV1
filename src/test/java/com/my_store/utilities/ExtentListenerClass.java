package com.my_store.utilities;

import org.testng.IExecutionListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentListenerClass implements IExecutionListener {

	ExtentSparkReporter htmlReporter;
	ExtentReports reports;
	ExtentTest test;

	@Override
	public void onExecutionStart() {

		// Create HTML Report
		htmlReporter = new ExtentSparkReporter("ExtentReport.html");

		// Create ExtentReports object
		reports = new ExtentReports();
		ReadConfig readconfig =new ReadConfig(); 

		// Attach Reporter
		reports.attachReporter(htmlReporter);

		// Report Information
		reports.setSystemInfo("Project Name", "My Store");
		reports.setSystemInfo("Tester", "Amol Mahajan");
		reports.setSystemInfo("Operating System", "Windows 11");
		reports.setSystemInfo("Browser", readconfig.getBrowser());
		htmlReporter.config().setDocumentTitle("Extent Report Demo");
		htmlReporter.config().setReportName("this is first report");
		htmlReporter.config().setTheme(Theme.DARK);
		;

	}

	@Override

	public void onExecutionFinish() {

		// Save the report
		reports.flush();

	}

	public void onTestFailure(ITestResult result) {

		System.out.println("Name of failed test : " + result.getName());

		test = reports.createTest(result.getName());
		test.log(Status.FAIL, MarkupHelper.createLabel("Test Case Failed : " + result.getName(), ExtentColor.RED));

	}

	public void onTestSkipped(ITestResult result) {

        test = reports.createTest(result.getName());

        test.log(Status.SKIP,MarkupHelper.createLabel( "Test Case Skipped : " + result.getName(), ExtentColor.YELLOW));
    }

	public void onTestPass(ITestResult result) {

        System.out.println("Name of pass test : " + result.getName());

        test = reports.createTest(result.getName());
test.log(Status.PASS, MarkupHelper.createLabel(
        "Test Case  : " + result.getName(),
        ExtentColor.RED) );

}}
