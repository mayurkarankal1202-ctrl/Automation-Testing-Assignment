package com.saucedemo.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;


import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

    public class ScreenshotUtil {
        public static String takeScreenshot(WebDriver driver, String fileNamePrefix) {
            try {
                TakesScreenshot ts = (TakesScreenshot) driver;
                File src = ts.getScreenshotAs(OutputType.FILE);
                String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
                String folder = "test-output/screenshots/";
                FileUtils.forceMkdir(new File(folder));
                String path = folder + fileNamePrefix + "_" + time + ".png";
                File dest = new File(path);
                FileUtils.copyFile(src, dest);
                return path;
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
    }


