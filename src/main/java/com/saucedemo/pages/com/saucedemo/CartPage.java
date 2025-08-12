package com.saucedemo.pages.com.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

        private final WebDriver driver;
        private final By cartLink = By.className("shopping_cart_link");
        private final By cartItemByName = By.xpath("//div[@class='cart_item']//div[@class='inventory_item_name' and text()='%s']");
        private final By checkoutButton = By.id("checkout");

        public CartPage(WebDriver driver) { this.driver = driver; }

        public void openCart() {
            driver.findElement(cartLink).click();
        }

        public boolean isProductInCart(String productName) {
            return driver.findElements(By.xpath(String.format("//div[@class='cart_item']//div[@class='inventory_item_name' and text()='%s']", productName))).size() > 0;
        }

        public void clickCheckout() {
            driver.findElement(checkoutButton).click();
        }
    }


