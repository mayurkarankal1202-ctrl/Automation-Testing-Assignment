package com.saucedemo.pages.com.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import java.util.List;
import java.util.stream.Collectors;

public class HomePage {



        private final WebDriver driver;
        private final By sortSelect = By.className("product_sort_container");
        private final By productName = By.className("inventory_item_name");
        private final By addToCartButtonByName = By.xpath("//div[@class='inventory_item']//div[@class='inventory_item_name' and text()='%s']/ancestor::div[@class='inventory_item']//button");

        public HomePage(WebDriver driver) { this.driver = driver; }

        public boolean isDisplayed() {
            return driver.getCurrentUrl().contains("inventory.html");
        }

        public void sortLowToHigh() {
            Select s = new Select(driver.findElement(sortSelect));
            s.selectByVisibleText("Price (low to high)");
        }

        public List<String> getProductNames() {
            List<WebElement> elems = driver.findElements(productName);
            return elems.stream().map(WebElement::getText).collect(Collectors.toList());
        }

        public void addProductToCartByName(String name) {
            By btn = By.xpath(String.format("//div[@class='inventory_item']//div[@class='inventory_item_name' and text()='%s']/ancestor::div[@class='inventory_item']//button", name));
            driver.findElement(btn).click();
        }
    }


