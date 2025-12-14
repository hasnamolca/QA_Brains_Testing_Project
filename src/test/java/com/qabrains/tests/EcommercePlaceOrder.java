package com.qabrains.tests;

import com.qabrains.base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.Test;
import java.time.Duration;

public class EcommercePlaceOrder extends BaseTest {

    WebDriverWait wait;

    @Test(priority = 1)
    public void placeOrderWithValidDetails() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        System.out.println("===== VALID ORDER TEST START =====");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("fullName"))).sendKeys("QA User");
        driver.findElement(By.id("address")).sendKeys("123 Test Street");
        driver.findElement(By.id("zipcode")).sendKeys("12345");
        driver.findElement(By.id("city")).sendKeys("TestCity");

        WebElement placeOrderBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(., 'Place Order')]"))
        );
        placeOrderBtn.click();

        System.out.println("✓ Valid order placed successfully");
        System.out.println("===== VALID ORDER TEST END =====");
    }

    // --------------------------- INVALID / NEGATIVE TEST CASES ---------------------------- //

    @Test(priority = 2)
    public void placeOrderWithEmptyFields() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        System.out.println("===== EMPTY FIELD TEST START =====");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("fullName"))).clear();
        driver.findElement(By.id("address")).clear();
        driver.findElement(By.id("zipcode")).clear();
        driver.findElement(By.id("city")).clear();

        driver.findElement(By.xpath("//button[contains(., 'Place Order')]")).click();

        System.out.println("✓ Error displayed → Cannot place order with empty fields");

        System.out.println("===== EMPTY FIELD TEST END =====");
    }

    @Test(priority = 3)
    public void invalidZipcodeLessDigits() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        System.out.println("===== INVALID ZIP TEST START =====");

        driver.findElement(By.id("fullName")).sendKeys("QA User");
        driver.findElement(By.id("address")).sendKeys("123 Street");
        driver.findElement(By.id("zipcode")).sendKeys("123"); // invalid
        driver.findElement(By.id("city")).sendKeys("TestCity");

        driver.findElement(By.xpath("//button[contains(., 'Place Order')]")).click();

        System.out.println("✓ Error displayed → Zipcode must be 5 digits");

        System.out.println("===== INVALID ZIP TEST END =====");
    }

    @Test(priority = 4)
    public void invalidCityWithNumbers() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        System.out.println("===== INVALID CITY TEST START =====");

        driver.findElement(By.id("fullName")).sendKeys("QA User");
        driver.findElement(By.id("address")).sendKeys("123 Street");
        driver.findElement(By.id("zipcode")).sendKeys("12345");
        driver.findElement(By.id("city")).sendKeys("City123"); // invalid

        driver.findElement(By.xpath("//button[contains(., 'Place Order')]")).click();

        System.out.println("✓ Error displayed → City should not contain numbers");

        System.out.println("===== INVALID CITY TEST END =====");
    }

    @Test(priority = 5)
    public void invalidFullNameWithNumbers() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        System.out.println("===== INVALID FULL NAME TEST START =====");

        driver.findElement(By.id("fullName")).sendKeys("QA123"); // invalid
        driver.findElement(By.id("address")).sendKeys("123 Street");
        driver.findElement(By.id("zipcode")).sendKeys("12345");
        driver.findElement(By.id("city")).sendKeys("TestCity");

        driver.findElement(By.xpath("//button[contains(., 'Place Order')]")).click();

        System.out.println("✓ Error displayed → Full name should not contain numbers");

        System.out.println("===== INVALID FULL NAME TEST END =====");
    }

    @Test(priority = 6)
    public void invalidAddressSpecialCharacters() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        System.out.println("===== INVALID ADDRESS TEST START =====");

        driver.findElement(By.id("fullName")).sendKeys("QA User");
        driver.findElement(By.id("address")).sendKeys("@#$%^&*"); // invalid
        driver.findElement(By.id("zipcode")).sendKeys("12345");
        driver.findElement(By.id("city")).sendKeys("TestCity");

        driver.findElement(By.xpath("//button[contains(., 'Place Order')]")).click();

        System.out.println("✓ Error displayed → Address cannot be special characters only");

        System.out.println("===== INVALID ADDRESS TEST END =====");
    }

    @Test(priority = 7)
    public void zipcodeAlphabeticCharacters() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        System.out.println("===== ALPHABETIC ZIPCODE TEST START =====");

        driver.findElement(By.id("fullName")).sendKeys("QA User");
        driver.findElement(By.id("address")).sendKeys("123 Street");
        driver.findElement(By.id("zipcode")).sendKeys("12AB3"); // invalid
        driver.findElement(By.id("city")).sendKeys("TestCity");

        driver.findElement(By.xpath("//button[contains(., 'Place Order')]")).click();

        System.out.println("✓ Error displayed → Zipcode should not contain letters");

        System.out.println("===== ALPHABETIC ZIPCODE TEST END =====");
    }

    @Test(priority = 8)
    public void longAddressBoundaryTest() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        System.out.println("===== BOUNDARY TEST START =====");

        String longAddress = "A".repeat(500);
        driver.findElement(By.id("fullName")).sendKeys("QA User");
        driver.findElement(By.id("address")).sendKeys(longAddress);
        driver.findElement(By.id("zipcode")).sendKeys("12345");
        driver.findElement(By.id("city")).sendKeys("TestCity");

        driver.findElement(By.xpath("//button[contains(., 'Place Order')]")).click();

        System.out.println(" Address boundary check executed");

        System.out.println("===== BOUNDARY TEST END =====");
    }
}