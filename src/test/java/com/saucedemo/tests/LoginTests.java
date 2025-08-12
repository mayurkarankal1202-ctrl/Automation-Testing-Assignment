package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.com.saucedemo.HomePage;
import com.saucedemo.pages.com.saucedemo.pages;
import com.saucedemo.utils.utils.TxtUtils;  // use TxtUtils now
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        // Pass path to your txt file here (with username,password per line)
        return TxtUtils.getDataFromTxt("src/test/resources/testdata/LoginData.txt");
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
