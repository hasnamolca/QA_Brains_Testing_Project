package com.qabrains.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class BaseTest {

    public WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        System.out.println("Chrome Launched");

        driver.manage().window().maximize();
        System.out.println("Window Maximized");

        driver.get("https://practice.qabrains.com/");
        System.out.println("URL Launched");
    }

    @AfterMethod
    public void tearDown() throws Exception {
        Thread.sleep(5000);   // WAIT for 5 seconds to SEE the screen
        System.out.println("===== Test Completed =====");
        driver.quit();
    }
}
