package com.my_store.utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentListenerClass implements ITestListener {

    ExtentSparkReporter sparkReporter;
    ExtentReports reports;
    ExtentTest test;

    @Override
    public void onStart(ITestContext context) {

        // Report Path
        sparkReporter = new ExtentSparkReporter(
                System.getProperty("user.dir") + "/test-output/ExtentReport.html");

        // Create Report Object
        reports = new ExtentReports();
        reports.attachReporter(sparkReporter);

        ReadConfig readconfig = new ReadConfig();

        // System Information
        reports.setSystemInfo("Project Name", "My Store");
        reports.setSystemInfo("Tester", "Amol Mahajan");
        reports.setSystemInfo("Operating System", "Windows 11");
        reports.setSystemInfo("Browser", readconfig.getBrowser());

        // Report Configuration
        sparkReporter.config().setDocumentTitle("Automation Report");
        sparkReporter.config().setReportName("My Store Automation Execution Report");
        sparkReporter.config().setTheme(Theme.DARK);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test = reports.createTest(result.getName());

        test.log(Status.PASS,
                MarkupHelper.createLabel(
                        "Test Case Passed : " + result.getName(),
                        ExtentColor.GREEN));

    }

    @Override
    public void onTestFailure(ITestResult result) {

        test = reports.createTest(result.getName());

        test.log(Status.FAIL,
                MarkupHelper.createLabel(
                        "Test Case Failed : " + result.getName(),
                        ExtentColor.RED));

        test.fail(result.getThrowable());

    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test = reports.createTest(result.getName());

        test.log(Status.SKIP,
                MarkupHelper.createLabel(
                        "Test Case Skipped : " + result.getName(),
                        ExtentColor.YELLOW));

    }

    @Override
    public void onFinish(ITestContext context) {

        reports.flush();

        System.out.println("Extent Report Generated Successfully.");

    }

}