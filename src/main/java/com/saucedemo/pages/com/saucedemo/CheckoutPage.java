package com.saucedemo.pages.com.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


    public class CheckoutPage {
        private WebDriver driver;
        private By firstName = By.id("first-name");
        private By lastName = By.id("last-name");
        private By postalCode = By.id("postal-code");
        private By continueBtn = By.id("continue");
        private By finishBtn = By.id("finish");
        private By successMsg = By.className("complete-header");

        public CheckoutPage(WebDriver driver) { this.driver = driver; }

        public void fillCheckoutInfo(String f, String l, String zip) {
            driver.findElement(firstName).sendKeys(f);
            driver.findElement(lastName).sendKeys(l);
            driver.findElement(postalCode).sendKeys(zip);
            driver.findElement(continueBtn).click();
        }

        public void finish() {
            driver.findElement(finishBtn).click();
        }

        public boolean isOrderComplete() {
            return driver.findElements(successMsg).size() > 0;
        }
    }


