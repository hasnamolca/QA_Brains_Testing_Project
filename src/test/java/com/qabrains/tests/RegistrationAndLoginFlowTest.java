package com.qabrains.tests;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.qabrains.base.BaseTest;
import com.qabrains.pages.RegistrationPage;
import com.qabrains.pages.LoginPage;

public class RegistrationAndLoginFlowTest extends BaseTest {

    @Test
    public void registrationThenLoginFlow() {
        try {
            // Step 1: Go to registration page
            driver.get("https://practice.qabrains.com/registration");

            RegistrationPage reg = new RegistrationPage(driver);
            String email = "qa_testers" + System.currentTimeMillis() + "@qabrains.com";
            String password = "Password123";

            // Step 2: Register user
            reg.registerUser("Hasna", "India", "Engineer", email, password);

          
            // Step 4: Navigate to login page
            driver.get("https://practice.qabrains.com/");

            // Step 5: Perform login with valid credentials
         
            LoginPage lp = new LoginPage(driver);
            lp.login("qa_testers@qabrains.com", "Password123");

            
            
            // Step 6: Scroll after login
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Flow test failed due to exception: " + e.getMessage());
        }
    }
}