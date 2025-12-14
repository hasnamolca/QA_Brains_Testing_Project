/*package com.qabrains.tests;

import com.qabrains.base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.Test;
import java.time.Duration;

public class EcommerceCheckoutTest extends BaseTest {

    @Test
    public void checkoutCart() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // VERIFY CART PAGE LOADED
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(., 'Cart')]")));
        System.out.println(" Cart page loaded successfully");

        // CLICK CHECKOUT
        WebElement checkoutBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(., 'Checkout')]"))
        );
        checkoutBtn.click();

        System.out.println(" Checkout button clicked");
    }
}*/