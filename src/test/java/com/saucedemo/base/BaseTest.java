package com.saucedemo.base;

import com.aventstack.extentreports.ExtentReports;
import com.saucedemo.report.report.ExtentManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.util.concurrent.TimeUnit;

public class BaseTest {
    protected WebDriver driver;
    protected static ExtentReports extent; // Made static & class-level

    @BeforeSuite
    public void beforeSuite() {
        extent = ExtentManager.getExtent();
    }

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        System.setProperty("Webdriver.chrome.driver", "C:\\Users\\Admin\\Downloads\\Chrome_Driver\\chrome-win64\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/v1/");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

//        @AfterSuite
//        public void afterSuite() {
//            if (extent != null) {
//                extent.flush();
//            }

    }
