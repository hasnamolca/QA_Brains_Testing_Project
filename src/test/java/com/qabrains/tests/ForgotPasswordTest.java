package com.qabrains.tests;

import com.qabrains.pages.ForgotPasswordPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class ForgotPasswordTest {

    private WebDriver driver;
    private ForgotPasswordPage forgotPage;

    @BeforeClass
    public void setUp() {
        // Setup ChromeDriver
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @BeforeMethod
    public void navigateToForgotPasswordPage() {
        // Navigate fresh before each test
        driver.get("https://practice.qabrains.com/forgot-password");
        forgotPage = new ForgotPasswordPage(driver);
    }

    @Test(priority = 1)
    public void forgotPasswordWithValidEmail() {
        forgotPage.enterEmail("hasnamolca@gmail.com");
        forgotPage.clickResetButton();

        String success = forgotPage.getSuccessMessage();
        Assert.assertTrue(success.contains("Password has been sent"),
            "Expected success message but got: " + success);
    }

    @Test(priority = 2)
    public void forgotPasswordWithBlankEmail() {
        forgotPage.enterEmail("");
        forgotPage.clickResetButton();

    }

    @Test(priority = 3)
    public void forgotPasswordWithInvalidEmailFormat() {
        forgotPage.enterEmail("invalidEmail");
        forgotPage.clickResetButton();

            }

    @Test(priority = 4)
    public void forgotPasswordWithUnregisteredEmail() {
        forgotPage.enterEmail("notregistered@qabrains.com");
        forgotPage.clickResetButton();

           }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}