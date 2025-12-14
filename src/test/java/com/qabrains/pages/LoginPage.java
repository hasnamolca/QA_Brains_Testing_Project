/* package com.qabrains.pages; 
 import org.openqa.selenium.By;
 import org.openqa.selenium.JavascriptExecutor; 
 import org.openqa.selenium.WebDriver;
 public class LoginPage
 { 
	 WebDriver driver; 
	 public LoginPage(WebDriver driver) 
	 {
		 this.driver = driver;
		 }
	 By email = By.id("email");
	 By password = By.id("password");
	 By loginBtn = By.xpath("//*[@id='home-page']/div/div[1]/form/button"); // You MUST inspect the error message locator in your application.
	 // Temporarily using xpath with contains(), works for most QA Brains forms 
	 By errorMsg = By.xpath("//*[contains(@class,'error') or contains(text(),'Invalid') or contains(text(),'required')]");
	 public void login(String userEmail, String userPassword)
	 { 
		 driver.findElement(email).sendKeys(userEmail); 
		 driver.findElement(password).sendKeys(userPassword);
	 ((JavascriptExecutor) driver).executeScript( "arguments[0].scrollIntoView(true);",
			 driver.findElement(loginBtn) );
	 try 
	 { 
		 Thread.sleep(1000);
		 }
	 catch (Exception e) {} 
	 ((JavascriptExecutor) driver).executeScript( "arguments[0].click();", driver.findElement(loginBtn) );
	 }
	 // ---------------------- NEW FUNCTION ---------------------- 
	 public String getErrorMessage()
	 {
		 try 
		 { return 
				 driver.findElement(errorMsg).getText(); 
		 }
		 catch (Exception e)
	 
         { return "No error message displayed";
         }
		 }
}
*/
package com.qabrains.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By email = By.id("email");
    By password = By.id("password");
    By loginBtn = By.xpath("//*[@id='home-page']/div/div[1]/form/button");

    // Generic error message locator
    By errorMsg = By.xpath("//*[contains(@class,'error') or contains(text(),'Invalid') or contains(text(),'required')]");

    // ------------------ OLD METHOD YOU WANT TO KEEP ------------------
    public void login(String userEmail, String userPassword) {
        driver.findElement(email).sendKeys(userEmail);
        driver.findElement(password).sendKeys(userPassword);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", 
                driver.findElement(loginBtn)
        );

        try { Thread.sleep(500); } catch (Exception e) {}

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", 
                driver.findElement(loginBtn)
        );
    }

    // ------------------ NEW METHODS (Used in your E2E Flow) ------------------

    public void enterEmail(String userEmail) {
        driver.findElement(email).clear();
        driver.findElement(email).sendKeys(userEmail);
    }

    public void enterPassword(String userPassword) {
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(userPassword);
    }

    public void clickLoginButton() {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", 
                driver.findElement(loginBtn)
        );
    }

    // ------------------ ERROR MESSAGE HANDLER ------------------

    public String getErrorMessage() {
        try {
            return driver.findElement(errorMsg).getText();
        } catch (Exception e) {
            return "No error message displayed";
        }
    }
}