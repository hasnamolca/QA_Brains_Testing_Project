package com.qabrains.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderSuccessPage {

    WebDriver driver;

    private By successHeading = By.xpath("//h3[contains(text(),'Thank you for your order')]");
    private By successMessage = By.xpath("//p[contains(text(),'Your order has been dispatched')]");

    public OrderSuccessPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getSuccessHeading() {
        return driver.findElement(successHeading).getText().trim();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText().trim();
    }
}