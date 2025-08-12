package com.saucedemo.base;

import com.aventstack.extentreports.ExtentReports;
import com.saucedemo.report.report.ExtentManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeSuite;
import com.aventstack.extentreports.ExtentReports;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.*;

import java.time.Duration;

    public class BaseTest {
        protected WebDriver driver;
        protected static ExtentReports extent;

        @BeforeSuite
        public void beforeSuite() {
            extent = ExtentManager.getExtent();
        }

        @BeforeMethod
        public void setup() {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();
            driver.get("https://www.saucedemo.com/v1/");
        }

        @AfterMethod
        public void tearDown() {
            if (driver != null) driver.quit();
        }

        @AfterSuite
        public void afterSuite() {
            if (extent != null) {
                extent.flush();
            }
        }
    }


