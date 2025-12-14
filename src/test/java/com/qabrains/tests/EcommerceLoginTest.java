package com.qabrains.tests;

import com.qabrains.base.BaseTest;
import com.qabrains.pages.LoginPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class EcommerceLoginTest extends BaseTest {

    private String baseUrl = "https://practice.qabrains.com/ecommerce";

    private WebDriverWait wait;

    private void initWait() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private void enterEmail(String email) {
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
        emailField.clear();
        emailField.sendKeys(email);
    }

    private void enterPassword(String password) {
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    private void clickLogin() {
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        loginButton.click();
    }

    // =========================
    // Test Methods
    // =========================

    @Test
    public void validLogin() {

        driver.get("https://practice.qabrains.com/ecommerce");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterEmail("test@qabrains.com");
        loginPage.enterPassword("Password123");
        loginPage.clickLoginButton();

        // Selenium 4 compatible wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement dashboard = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".dashboard"))
        );

        Assert.assertTrue(dashboard.isDisplayed(), "Dashboard should be visible after login");
    }

    @Test
    public void invalidEmail() {
        driver.get(baseUrl);
        initWait();

        enterEmail("nonexistent@example.com");
        enterPassword("validpassword");
        clickLogin();

        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error")));
        Assert.assertTrue(error.isDisplayed(), "Error message should be displayed for invalid email");
    }

    @Test
    public void invalidPassword() {
        driver.get(baseUrl);
        initWait();

        enterEmail("validuser@example.com");
        enterPassword("wrongpassword");
        clickLogin();

        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error")));
        Assert.assertTrue(error.isDisplayed(), "Error message should be displayed for invalid password");
    }

    @Test
    public void emptyEmailPassword() {
        driver.get(baseUrl);
        initWait();

        enterEmail("");
        enterPassword("");
        clickLogin();

        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error")));
        Assert.assertTrue(error.isDisplayed(), "Error message should be displayed for empty email/password");
    }

    @Test
    public void invalidEmailFormat() {
        driver.get(baseUrl);
        initWait();

        enterEmail("invalidemail");
        enterPassword("validpassword");
        clickLogin();

        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error")));
        Assert.assertTrue(error.isDisplayed(), "Error message should be displayed for invalid email format");
    }
}