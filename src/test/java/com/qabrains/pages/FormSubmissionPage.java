/*package com.qabrains.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class FormSubmissionPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "name")
    WebElement nameField;

    @FindBy(id = "email")
    WebElement emailField;

    @FindBy(id = "contact")
    WebElement contactField;

    @FindBy(id = "date")
    WebElement dateField;

    @FindBy(id = "file")
    WebElement fileUploadField;

    @FindBy(name = "color")
    List<WebElement> colorOptions;

    @FindBy(name = "food")
    List<WebElement> foodOptions;

    @FindBy(id = "country")
    WebElement countryDropdown;

    @FindBy(css = "button[type='submit']")
    WebElement submitButton;

    @FindBy(css = "div.mb-5.flex.items-center.justify-center svg")
    WebElement successIcon;

    public FormSubmissionPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void submitForm(String name, String email, String contact, String date, String filePath,
                           String color, List<String> foods, String country) {

        wait.until(ExpectedConditions.visibilityOf(nameField)).sendKeys(name);
        wait.until(ExpectedConditions.visibilityOf(emailField)).sendKeys(email);
        wait.until(ExpectedConditions.visibilityOf(contactField)).sendKeys(contact);
        wait.until(ExpectedConditions.visibilityOf(dateField)).sendKeys(date);
        wait.until(ExpectedConditions.visibilityOf(fileUploadField)).sendKeys(filePath);

        // radio
        for (WebElement option : colorOptions) {
            if (option.getAttribute("value").equalsIgnoreCase(color)) {
                wait.until(ExpectedConditions.elementToBeClickable(option)).click();
                break;
            }
        }

        // checkboxes
        for (WebElement option : foodOptions) {
            String val = option.getAttribute("value").trim();
            System.out.println("Food option found: " + val);
            if (foods.stream().anyMatch(f -> f.equalsIgnoreCase(val))) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);
                wait.until(ExpectedConditions.elementToBeClickable(option)).click();
            }
        }

        // dropdown
        Select selectCountry = new Select(wait.until(ExpectedConditions.visibilityOf(countryDropdown)));
        try {
            selectCountry.selectByVisibleText(country.trim());
        } catch (Exception e) {
            selectCountry.selectByValue(country.trim());
        }

             

        // submit
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();

        // scroll up after submit
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
    }

    public boolean isSuccessIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(successIcon)).isDisplayed();
    }
}*/
package com.qabrains.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.io.File;
import java.time.Duration;
import java.util.List;

public class FormSubmissionPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "name")
    WebElement nameField;

    @FindBy(id = "email")
    WebElement emailField;

    @FindBy(id = "contact")
    WebElement contactField;

    @FindBy(id = "date")
    WebElement dateField;

    @FindBy(id = "file")
    WebElement fileUploadField;

    @FindBy(name = "color")
    List<WebElement> colorOptions;

    @FindBy(name = "food")
    List<WebElement> foodOptions;

    @FindBy(id = "country")
    WebElement countryDropdown;

    @FindBy(css = "button[type='submit']")
    WebElement submitButton;

    @FindBy(css = "div.mb-5.flex.items-center.justify-center svg")
    WebElement successIcon;

    public FormSubmissionPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void submitForm(String name, String email, String contact, String date, String filePath,
                           String color, List<String> foods, String country) {

        wait.until(ExpectedConditions.visibilityOf(nameField)).sendKeys(name);
        wait.until(ExpectedConditions.visibilityOf(emailField)).sendKeys(email);
        wait.until(ExpectedConditions.visibilityOf(contactField)).sendKeys(contact);
        wait.until(ExpectedConditions.visibilityOf(dateField)).sendKeys(date);

        //  file upload
        if (filePath != null && !filePath.isEmpty()) {
            File file = new File(filePath);
            if (file.exists()) {
                wait.until(ExpectedConditions.visibilityOf(fileUploadField))
                    .sendKeys(file.getAbsolutePath());
            } else {
                System.out.println("Invalid file path: " + filePath);
            }
        }

        //  Radio button
        for (WebElement option : colorOptions) {
            if (option.getAttribute("value").equalsIgnoreCase(color)) {
                wait.until(ExpectedConditions.elementToBeClickable(option)).click();
                break;
            }
        }

        // Checkboxes with JS fallback
        for (WebElement option : foodOptions) {
            String val = option.getAttribute("value").trim();
            if (foods.stream().anyMatch(f -> f.equalsIgnoreCase(val))) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);
                try {
                    wait.until(ExpectedConditions.elementToBeClickable(option)).click();
                } catch (ElementClickInterceptedException e) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
                }
            }
        }

        // Dropdown 
        Select selectCountry = new Select(wait.until(ExpectedConditions.visibilityOf(countryDropdown)));
        try {
            selectCountry.selectByVisibleText(country.trim());
        } catch (NoSuchElementException e) {
            System.out.println("Country not found in dropdown: " + country);
        }

        // Submit
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();

        //  Scroll up after submit
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
    }

    public boolean isSuccessIconDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(successIcon)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}