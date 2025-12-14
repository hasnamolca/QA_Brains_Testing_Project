package com.qabrains.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage {

    WebDriver driver;

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    By addToCartBtn = By.xpath("//button[contains(text(),'Add to Cart')]");

    public void clickAddToCart() {
        driver.findElement(addToCartBtn).click();
    }
}