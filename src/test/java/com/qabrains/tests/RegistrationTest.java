package com.qabrains.tests;

import com.qabrains.base.BaseTest;
import com.qabrains.pages.RegistrationPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

    @DataProvider(name = "registrationData")
    public Object[][] registrationData() {
        return new Object[][] {
            // name, country, accountType, email, password, expectedMessage, isSuccess
        	
          //  Valid case
            {"Hasna", "India", "Engineer", "hasna@example.com", "Password123!", "Registration Successful", true},

          //  Duplicate email
            {"Hasna", "India", "Engineer", "hasna@example.com", "Password123!", "Email already exists", false},

            // Invalid email format
            {"Hasna", "India", "Engineer", "invalidEmail", "Password123!", "Invalid email format", false},

            //  Weak password
            {"Hasna", "India", "Engineer", "weakpass@example.com", "123", "Password too weak", false},

            //  Empty name
            {"", "India", "Engineer", "empty@example.com", "Password123!", "Name is required", false},

            //  Empty country
            {"Hasna", "", "Engineer","super@example.com", "Password123!", "Country is required", false},

            //  Empty account type
            {"Hasna", "India", "","expert@example.com", "Password123!", "Account type is required", false},

            //  Empty email
            {"Hasna", "India", "Engineer", "", "Password123!", "Email is required", false},

            // Empty password
            {"Hasna", "India", "Engineer", "nopass@example.com", "", "Password is required", false},

            //  Mismatched confirm password
            {"Hasna", "India", "Engineer", "mismatch@example.com", "Password123!", "Passwords do not match", false},
    
        	// 2 fields empty
        	  {"", "", "Engineer", "hasna@example.com", "Password123!", "Registration Successful", true},	
       
            {"Aiza", "", "Engineer", "", "Password123!", "Registration Successful", true},
            
            {"Ayra", "Australia", "Engineer", "hasna@example.com", "", "Registration Successful", true},
            
            {"Ayra", "India", "", "hasna@example.com", "", "Registration Successful", true}
        };
    }

    @Test(dataProvider = "registrationData")
    public void registrationFlowTest(String name, String country, String accountType,
                                     String email, String password,
                                     String expectedMessage, boolean isSuccess) {
        driver.get("https://practice.qabrains.com/registration");

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.registerUser(name, country, accountType, email, password);

       
    }
}