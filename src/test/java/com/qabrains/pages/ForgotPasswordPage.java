package com.qabrains.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ForgotPasswordPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By emailField = By.id("email"); 
    private By resetButton = By.cssSelector("button.btn-submit"); 
    private By successMessageContainer = By.cssSelector("div.success-msg"); 
    private By successMessageText = By.cssSelector("div.success-msg p"); // success message text
    private By errorMessage = By.cssSelector(".error"); // adjust if error messages use a different class

    // Constructor
    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Actions
    public void enterEmail(String email) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        field.clear();
        field.sendKeys(email);
    }

    public void clickResetButton() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(resetButton));
        btn.click();
    }

    // Getters
    public String getSuccessMessage() {
        WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageText));
        return msg.getText();
    }

    public String getErrorMessage() {
        try {
            WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
            return msg.getText();
        } catch (Exception e) {
            return null;
        }
    }
}