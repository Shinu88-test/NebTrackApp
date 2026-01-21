package com.pagetest;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.trackinginfo.TrackingInfo;
import com.base.Base;
import com.pages.Home;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import utils.ConfigReader;

public class HomeTest extends Base {
	
	@Test(groups = {"ui"},description = "Validate UI data matches API data")
	public void validateUIData() throws InterruptedException {
				
	// Read URL from config 
		Base.getDriver().get(ConfigReader.get("demoAppUrl"));
		
	//Get API data
		TrackingInfo apiResponse = new TrackingInfo();
		List<String> apiRecords = apiResponse.extractTrackingInfoFromAPI();
		//System.out.println("API Records: " + apiRecords);
	
	//Get UI data	
		 Home home = new Home();
		 home.clickonLoadBtn();		
         List<String> uiRecords = home.getUIRecords();    
         
     // System.out.println(uiRecords);

   // --------- Basic Validations ---------
        
        Assert.assertFalse(apiRecords.isEmpty(), "API data should not be empty");
        Assert.assertFalse(uiRecords.isEmpty(), "UI data should not be empty");
        
   // Validate record counts
        Assert.assertEquals(apiRecords.size(), 30, "API should return 30 records");
        Assert.assertEquals(uiRecords.size(), 30, "UI should display 30 records");

   // Validate sizes match
        Assert.assertEquals(uiRecords.size(), apiRecords.size(), "UI and API record counts do not match");
               
        
   // --------- Compare UI vs API ---------
        Set<String> apiSet = new HashSet<>(apiRecords);
        Set<String> uiSet = new HashSet<>(uiRecords);

        Assert.assertEquals(uiSet, apiSet, "UI and API data mismatch!");

    }
 }



