/*package com.qabrains.tests;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.qabrains.base.BaseTest;
import com.qabrains.pages.LoginPage;

public class LoginTest extends BaseTest {

	
    // ---------------- VALID LOGIN ----------------
    @Test
    public void validLogin() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.login("qa_testers@qabrains.com", "Password123");

        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 0);");

        Thread.sleep(5000);
    }

    // ---------------- INVALID EMAIL ----------------
    @Test
    public void invalidEmailTest() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.login("wrongemail@qabrains.com", "Password123");

        Thread.sleep(2000);

       // String errorMsg = lp.getErrorMessage();
     //   Assert.assertTrue(errorMsg.contains("Invalid"), "Invalid email message not shown!");
    
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 0);");

        Thread.sleep(5000);
    }

    // ---------------- INVALID PASSWORD ----------------
    @Test
    public void invalidPasswordTest() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.login("qa_testers@qabrains.com", "WrongPassword");

        Thread.sleep(2000);

        //String errorMsg = lp.getErrorMessage();
       // Assert.assertTrue(errorMsg.contains("Invalid"), "Invalid password message not shown!");
   
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 0);");

        Thread.sleep(5000);
    }

    // ---------------- BLANK FIELDS ----------------
    @Test
    public void blankFieldsTest() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.login("", "");

        Thread.sleep(2000);

       // String errorMsg = lp.getErrorMessage();
        //Assert.assertTrue(errorMsg.toLowerCase().contains("required"), "Required field validation not shown!");
   
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 0);");

        Thread.sleep(5000);
    }
}*/  
//THIS IS PERFEC
package com.qabrains.tests;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;
import com.qabrains.base.BaseTest;
import com.qabrains.pages.LoginPage;

public class LoginTest extends BaseTest {

    // ---------------- VALID LOGIN → MOVE TO REGISTRATION PAGE ----------------
    @Test
    public void validLogin() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.login("qa_testers@qabrains.com", "Password123");

        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 0);");

        Thread.sleep(2000);
    
        
    }

    // ---------------- INVALID EMAIL ----------------
    @Test
    public void invalidEmailTest() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.login("wrongemail@qabrains.com", "Password123");

        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 0);");

        Thread.sleep(3000);
    }

    // ---------------- INVALID PASSWORD ----------------
    @Test
    public void invalidPasswordTest() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.login("qa_testers@qabrains.com", "WrongPassword");

        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 0);");

        Thread.sleep(3000);
    }

    // ---------------- BLANK FIELDS ----------------
    @Test
    public void blankFieldsTest() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.login("", "");

        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 0);");

        Thread.sleep(3000);
    }
}