/*package com.qabrains.tests;

import com.qabrains.base.BaseTest;
import com.qabrains.pages.FormSubmissionPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

public class FormSubmissionTest extends BaseTest {

    @Test
    public void testFormSubmissionSuccess() {
        driver.get("https://practice.qabrains.com/form-submission");
        FormSubmissionPage formPage = new FormSubmissionPage(driver);

        List<String> foods = Arrays.asList("Pasta", "Pizza");

        formPage.submitForm(
            "Hasna",
            "hasna@example.com",
            "880123456789",
            "2025-11-26",
            "C:\\SeleniumIDE\\LoginTest.java", // must exist
            "Red",                             // radio button
            foods,                             // checkboxes
            "India"                            // dropdown
        );

        Assert.assertTrue(formPage.isSuccessIconDisplayed(),
                "Success icon not displayed — form submission failed!");
    }
}*/
package com.qabrains.tests;

import com.qabrains.base.BaseTest;
import com.qabrains.pages.FormSubmissionPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

public class FormSubmissionTest extends BaseTest {

    @DataProvider(name = "formData")
    public Object[][] getFormData() {
        return new Object[][]
        		{
  
  //  Valid case
            {"Hasna", "hasna@example.com", "880123456789", "2025-11-26",
             "C:\\SeleniumIDE\\LoginTest.java", "Red", Arrays.asList("Pasta"), "India", true},
    
  //  Another valid case with different inputs
        	{"Bilal", "bilal@test.com", "880123456789", "2025-12-01",
        		 "C:\\SeleniumIDE\\LoginTest.java", "Blue", Arrays.asList("Pizza", "Burger"), "India", true},
  //  Missing name
            {"", "hasna@example.com", "880123456789", "2025-11-26",
             "C:\\SeleniumIDE\\LoginTest.java", "Red", Arrays.asList("Pasta"), "India", false},

  //  Invalid email format
            {"Hasna", "invalid-email", "880123456789", "2025-11-26",
             "C:\\SeleniumIDE\\LoginTest.java", "Red", Arrays.asList("Pizza"), "India", false},   
             
  //  Invalid mobile number (too short)
                 {"Hasna", "hasna@example.com", "88012345689", "2025-11-26",
            	 "C:\\SeleniumIDE\\LoginTest.java", "Green", Arrays.asList("Pasta"), "India", true},
            
  // Blank file upload
           // {"Learner", "learner@test.com", "880123456789", "2025-11-26",
             //"", "Red", Arrays.asList("Burger"), "Canada", false},

              
  //  Invalid file path
            //{"Hasna", "hasna@example.com", "880123456789", "2025-11-26",
            // "C:\\InvalidPath\\nofile.txt", "Red", Arrays.asList("Pizza"), "India", false},
             
  //  Invalid date format
        	     	{"Aiza", "tester@test.com", "880123456789", "26-11-2025",
        		 "C:\\SeleniumIDE\\LoginTest.java", "Red", Arrays.asList("Pizza"), "Germany", true},
         
 //  Valid case with multiple foods and different country
          {"Ayesha", "ayesha@test.com", "880123456789", "2025-12-15",
        	"C:\\SeleniumIDE\\LoginTest.java", "Green", Arrays.asList("Pasta", "Pizza", "Burger"), "Australia", true}
    };
    }
    @Test(dataProvider = "formData")
    public void testFormSubmission(String name, String email, String contact, String date,
                                   String filePath, String color, List<String> foods,
                                   String country, boolean expectedSuccess) {

        driver.get("https://practice.qabrains.com/form-submission");
        FormSubmissionPage formPage = new FormSubmissionPage(driver);

        formPage.submitForm(name, email, contact, date, filePath, color, foods, country);

        boolean actualSuccess = formPage.isSuccessIconDisplayed();
        Assert.assertEquals(actualSuccess, expectedSuccess,
                "Form submission result did not match expected outcome!");
    }
}