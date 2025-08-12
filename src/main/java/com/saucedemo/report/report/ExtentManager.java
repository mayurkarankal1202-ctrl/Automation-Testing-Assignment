package com.saucedemo.report.report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

    public class ExtentManager {
        private static ExtentReports extent;
        public static synchronized ExtentReports getExtent() {
            if (extent == null) {
                ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
                spark.config().setReportName("SauceDemo Automation Report");
                extent = new ExtentReports();
                extent.attachReporter(spark);
                extent.setSystemInfo("Tester", "Your Name");
            }
            return extent;
        }
    }


