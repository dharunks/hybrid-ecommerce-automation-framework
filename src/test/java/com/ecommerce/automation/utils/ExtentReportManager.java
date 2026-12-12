
package com.ecommerce.automation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static ExtentReports getInstance() {

        if (extent == null) {

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter(
                            "target/ExtentReports/ExtentReport.html"
                    );

            reporter.config().setDocumentTitle("Automation Test Report");
            reporter.config().setReportName("E-Commerce Hybrid Automation");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
            
            System.out.println("Extent Report initialized at: target/ExtentReports/ExtentReport.html");

            extent.setSystemInfo("Project", "E-Commerce Automation");
            extent.setSystemInfo("Framework", "Selenium + Cucumber + TestNG");
            extent.setSystemInfo("Language", "Java");
        }

        return extent;
    }

    public static void createTest(String scenarioName) {
        test.set(getInstance().createTest(scenarioName));
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    public static void removeTest() {
    	System.out.println("Extent Report test context removed");
        test.remove();
    }
}
