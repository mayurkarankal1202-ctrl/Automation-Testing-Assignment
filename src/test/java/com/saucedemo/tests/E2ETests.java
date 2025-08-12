package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.listeners.TestListener1;
import com.saucedemo.pages.com.saucedemo.CartPage;
import com.saucedemo.pages.com.saucedemo.CheckoutPage;
import com.saucedemo.pages.com.saucedemo.HomePage;
import com.saucedemo.pages.com.saucedemo.pages;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener1.TestListener.class)
public class E2ETests extends BaseTest {

    @BeforeMethod
    public void login() {
        // Login using a valid default credential (standard_user)
        pages.LoginPage lp = new pages.LoginPage(driver);
        lp.login("standard_user", "secret_sauce");
    }

    @Test(priority = 1)
    public void productFiltering_printNames() {
        HomePage home = new HomePage(driver);
        home.sortLowToHigh();
        home.getProductNames().forEach(System.out::println);
        // Optional: verify sorting by collecting prices and asserting order
    }

    @Test(priority = 2, dependsOnMethods = "productFiltering_printNames")
    public void cartOperations_addFirstProduct_verify() {
        HomePage home = new HomePage(driver);
        String first = home.getProductNames().get(0);
        home.addProductToCartByName(first);

        CartPage cart = new CartPage(driver);
        cart.openCart();
        Assert.assertTrue(cart.isProductInCart(first), "Product not found in cart: " + first);
    }

    @Test(priority = 3, dependsOnMethods = "cartOperations_addFirstProduct_verify")
    public void checkout_completePurchase_verifySuccess() {
        CartPage cart = new CartPage(driver);
        cart.openCart();
        cart.clickCheckout();

        CheckoutPage cp = new CheckoutPage(driver);
        cp.fillCheckoutInfo("John", "Doe", "12345");
        cp.finish();

        Assert.assertTrue(cp.isOrderComplete(), "Order was not completed");
    }
}
