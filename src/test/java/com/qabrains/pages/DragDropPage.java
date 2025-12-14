package com.qabrains.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class DragDropPage {
    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    @FindBy(xpath = "//div[text()='Drag Me']")
    WebElement sourceItem;

    @FindBy(xpath = "//div[text()='Drop Here']")
    WebElement targetArea;

    public DragDropPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

    public void dragAndDropItem() {
        wait.until(ExpectedConditions.visibilityOf(sourceItem));
        wait.until(ExpectedConditions.visibilityOf(targetArea));

        actions.dragAndDrop(sourceItem, targetArea).perform();
    }

    public boolean isItemDropped() {
        return targetArea.getText().contains("Dropped");
    }
}