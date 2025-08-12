package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.com.saucedemo.HomePage;
import com.saucedemo.pages.com.saucedemo.pages;
import com.saucedemo.utils.utils.ExcelUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class LoginTests {


    @Listeners(com.saucedemo.listeners.TestListener.class)
    public class LoginTests extends BaseTest {

        @DataProvider(name = "loginData")
        public Object[][] loginData() {
            String path = "src/test/resources/testdata/LoginData.xlsx";
            return ExcelUtils.readExcel(path, "Sheet1");
        }

        @Test(dataProvider = "loginData")
        public void homepageLoadAfterLogin(String username, String password) {
            pages.LoginPage loginPage = new pages.LoginPage(driver);
            loginPage.login(username, password);

            HomePage home = new HomePage(driver);
            boolean displayed = home.isDisplayed();
            Assert.assertTrue(displayed, "Homepage did not load for user: " + username);
        }
    }

}
