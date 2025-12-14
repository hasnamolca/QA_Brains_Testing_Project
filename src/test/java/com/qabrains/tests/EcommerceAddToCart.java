package com.qabrains.tests;

import com.qabrains.base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class EcommerceAddToCart extends BaseTest {

    @Test
    public void addProductsToCart() {

        driver.get("https://practice.qabrains.com/ecommerce");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // LOGIN
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(., 'Login')]"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email"))).sendKeys("test@qabrains.com");
        driver.findElement(By.id("password")).sendKeys("Password123");
        driver.findElement(By.xpath("//button[contains(., 'Login')]")).click();

        System.out.println("✓ Login successful");

        // LOAD PRODUCT LIST
        List<WebElement> products = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.cssSelector("div.flex.flex-col.gap-3.relative.group")
                )
        );

        int productsToAdd = Math.min(3, products.size());

        for (int i = 0; i < productsToAdd; i++) {

            // Open product detail
            products.get(i).click();

            // Increase quantity
            WebElement plusBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='+']"))
            );
            plusBtn.click();

            // Add to cart
            WebElement addToCartBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Add to cart']"))
            );
            addToCartBtn.click();

            System.out.println("✓ Added product " + (i + 1) + " to cart");

            driver.navigate().back();

            // Reload product list
            products = wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            By.cssSelector("div.flex.flex-col.gap-3.relative.group")
                    )
            );
        }

        // OPEN CART
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement cartButton = wait1.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//path[contains(@d,'528.12')]/ancestor::button")
                )
        );
        cartButton.click();

        // REMOVE ONE PRODUCT
        WebElement removeBtn = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("(//button[contains(., 'Remove')])[1]"))
        );
        removeBtn.click();

        System.out.println("✓ Removed 1 product from cart");
    }
}