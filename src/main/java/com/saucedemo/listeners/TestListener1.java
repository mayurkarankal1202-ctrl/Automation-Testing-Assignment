package com.saucedemo.listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.saucedemo.report.report.ExtentManager;
import com.saucedemo.utils.ScreenshotUtil;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener1 {

    public static class TestListener implements ITestListener {
        private final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

        @Override
        public void onTestStart(ITestResult result) {
            ExtentTest test = ExtentManager.getExtent().createTest(result.getMethod().getMethodName());
            testThread.set(test);
        }

        @Override
        public void onTestSuccess(ITestResult result) {
            testThread.get().log(Status.PASS, "Test passed");
        }

        @Override
        public void onTestFailure(ITestResult result) {
            testThread.get().log(Status.FAIL, result.getThrowable());
            // attempt to take screenshot using the test instance's driver
            Object currentClass = result.getInstance();
            try {
                java.lang.reflect.Field f = currentClass.getClass().getSuperclass().getDeclaredField("driver");
                f.setAccessible(true);
                org.openqa.selenium.WebDriver driver = (org.openqa.selenium.WebDriver) f.get(currentClass);
                String path = ScreenshotUtil.takeScreenshot(driver, result.getMethod().getMethodName());
                if (path != null) testThread.get().addScreenCaptureFromPath(path);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override
        public void onTestSkipped(ITestResult result) {
            testThread.get().log(Status.SKIP, "Test skipped");
        }

        // unused
        @Override public void onStart(ITestContext context) {}
        @Override public void onFinish(ITestContext context) {}
        @Override public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}
    }

}
