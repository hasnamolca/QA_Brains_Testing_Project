package com.qabrains.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    // ============================
    // 🔥 Declare Locators Here
    // ============================
    private By checkoutBtn = By.xpath("//span[text()='Checkout']");
    private By placeOrderBtn = By.xpath("//button[normalize-space()='Place Order']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ============================
    // 🔥 Click Checkout Button
    // ============================
    public void clickCheckoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn)).click();
    }

    // ============================
    // 🔥 Fill Shipping Details
    // ============================
    public void fillShippingDetails(String fname, String lname, String country, String zip) {

        driver.findElement(By.id("address-first-name")).sendKeys(fname);
        driver.findElement(By.id("address-last-name")).sendKeys(lname);
        driver.findElement(By.id("address-zip-code")).sendKeys(zip);

        // If there's a country dropdown, add it later.
    }

    // ============================
    // 🔥 Place Order
    // ============================
    public void placeOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn)).click();
    }
}