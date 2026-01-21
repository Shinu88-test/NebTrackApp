package com.pagetest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.base.Base;
import com.pages.TestForm;

import utils.ConfigReader;

public class TestFormTest extends Base {
	
	
@Test(groups = {"ui"})
public void validateFormRequiredFields() {
		
		 Base.getDriver().get(ConfigReader.get("formUrl"));
		 TestForm form = new TestForm();
     
		    // 1. Click Next without entering anything
	        form.clickNext();
	        Assert.assertEquals(form.getErrorMsg(), "Full Name is required");

	        // 2. Fill Full Name only
	        form.enterFullName("Jo");
	        form.clickNext();
	        Assert.assertEquals(form.getErrorMsg(), "Full Name must be at least 3 characters");
	        form.clearFullName();
	        form.enterFullName("John Doe");

	        // 3. Fill Email only
	        form.enterEmail("john@testcom");
	        form.clickNext();
	        Assert.assertEquals(form.getErrorMsg(), "Enter a valid Email");
	        form.clearEmail();
	        form.enterEmail("john@test.com");
	        form.clickNext();
	        Assert.assertEquals(form.getErrorMsg(), "Age is required");

	        // 4. Fill Age only
	        form.enterAge("3");
	        form.clickNext();
	        Assert.assertEquals(form.getErrorMsg(), "Age must be 18 or above");
	        form.clearAge();
	        form.enterAge("34");
	        form.clickNext();
	        Assert.assertEquals(form.getErrorMsg(), "Country is required");

	        // 5. Select Country
	        form.selectCountry();
	        form.clickNext();

	        
	        // 6. Fill Phone
	        form.enterPhone("12345678901");
	        form.clickNext();
	        Assert.assertEquals(form.getErrorMsg(), "Phone must be exactly 10 digits");
	        form.clearPhone();
	        form.enterPhone("1234567890");
	        form.clickNext();
	        // Terms checkbox must appear
	        Assert.assertTrue(form.isTermsDisplayed());

	        // 7. Complete submission
	        form.checkTerms();
	        form.clickSubmit();
	        Assert.assertEquals(form.getSuccessPageTitle(), "Success 🎉");
	}		
	
}
