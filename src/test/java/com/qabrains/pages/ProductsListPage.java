/*package com.qabrains.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsListPage {

    WebDriver driver;

    public ProductsListPage(WebDriver driver) {
        this.driver = driver;
    }

    // Click first product card
    By firstProduct = By.cssSelector("a[href*='product-details?id']");

    public void clickFirstProduct() {
        driver.findElement(firstProduct).click();
    }
}*/
package com.qabrains.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsListPage {

    WebDriver driver;
    WebDriverWait wait;

    private By firstProduct = By.cssSelector(".product-card"); // update if different
    private By addToCartButton = By.xpath("(//button[text()='Add to Cart'])[1]");

    public ProductsListPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
        System.out.println("✔ First product clicked");
    }

    public void clickAddToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
        System.out.println("✔ Product added to cart");
    }
}