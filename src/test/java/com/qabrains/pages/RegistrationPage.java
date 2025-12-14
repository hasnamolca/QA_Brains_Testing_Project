package com.qabrains.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class RegistrationPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "name")
    WebElement nameField;

    @FindBy(id = "country")
    WebElement countryDropdown;

    @FindBy(id = "account")
    WebElement accountTypeDropdown;

    @FindBy(id = "email")
    WebElement emailField;

    @FindBy(id = "password")
    WebElement passwordField;

    @FindBy(id = "confirm_password")
    WebElement confirmPasswordField;

    @FindBy(css = "button[type='submit']")
    WebElement submitButton;

    // Success message <h2>
    @FindBy(xpath = "//h2[contains(text(),'Registration Successful')]")
    WebElement successMessage;

    // Error message for duplicate email
    @FindBy(xpath = "//div[contains(text(),'Email already exists')]")
    WebElement errorMessage;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void enterName(String name) {
        if (name != null && !name.isEmpty()) {
            wait.until(ExpectedConditions.visibilityOf(nameField)).sendKeys(name);
        }
    }

    public void enterEmail(String email) {
        if (email != null && !email.isEmpty()) {
            wait.until(ExpectedConditions.visibilityOf(emailField)).sendKeys(email);
        }
    }

    public void enterPassword(String password) {
        if (password != null && !password.isEmpty()) {
            wait.until(ExpectedConditions.visibilityOf(passwordField)).sendKeys(password);
            wait.until(ExpectedConditions.visibilityOf(confirmPasswordField)).sendKeys(password);
        }
    }

    public void selectCountry(String country) {
        if (country != null && !country.isEmpty()) {
            new Select(wait.until(ExpectedConditions.visibilityOf(countryDropdown)))
                    .selectByVisibleText(country);
        }
    }

    public void selectAccountType(String accountType) {
        if (accountType != null && !accountType.isEmpty()) {
            new Select(wait.until(ExpectedConditions.visibilityOf(accountTypeDropdown)))
                    .selectByVisibleText(accountType);
        }
    }

    public void submitForm() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitButton);
        }
    }

    public void registerUser(String name, String country, String accountType, String email, String password) {
        enterName(name);
        selectCountry(country);
        selectAccountType(accountType);
        enterEmail(email);
        enterPassword(password);
        submitForm();
    }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOf(successMessage)).getText();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(errorMessage)).getText();
    }
}