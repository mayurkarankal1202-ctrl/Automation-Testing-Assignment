package com.saucedemo.listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.saucedemo.base.BaseTest;
import com.saucedemo.report.report.ExtentManager;
import com.saucedemo.utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Listeners;
import java.lang.reflect.Field;

public class TestListener1 implements ITestListener {

    private final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();


    @Listeners(TestListener1.class)
    public class LoginTests extends BaseTest {
        // your tests here
    }


    @Listeners(com.saucedemo.listeners.TestListener1.class)
    public class MyTest {
        // your test methods
    }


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

        try {
            // Access the driver field from the base test class
            Object currentClass = result.getInstance();
            Field f = currentClass.getClass().getSuperclass().getDeclaredField("driver");
            f.setAccessible(true);
            WebDriver driver = (WebDriver) f.get(currentClass);

            String path = ScreenshotUtil.takeScreenshot(driver, result.getMethod().getMethodName());
            if (path != null) {
                testThread.get().addScreenCaptureFromPath(path);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        testThread.get().log(Status.SKIP, "Test skipped");
    }

    @Override
    public void onStart(ITestContext context) {}

    @Override
    public void onFinish(ITestContext context) {}

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}
}
