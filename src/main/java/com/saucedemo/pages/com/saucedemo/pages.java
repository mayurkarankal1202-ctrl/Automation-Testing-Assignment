package com.saucedemo.pages.com.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class pages {

    public static class LoginPage {
        private WebDriver driver;
        private By user = By.id("user-name");
        private By pass = By.id("password");
        private By loginBtn = By.id("login-button");

        public LoginPage(WebDriver driver) { this.driver = driver; }

        public void login(String username, String password) {
            driver.findElement(user).clear();
            driver.findElement(user).sendKeys(username);
            driver.findElement(pass).clear();
            driver.findElement(pass).sendKeys(password);
            driver.findElement(loginBtn).click();
        }
    }

}
