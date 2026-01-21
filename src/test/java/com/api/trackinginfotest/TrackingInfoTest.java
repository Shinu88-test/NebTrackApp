package com.api.trackinginfotest;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.trackinginfo.TrackingInfo;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class TrackingInfoTest {
	
	@Test(groups = {"api"})	
	public void validateTrackingInforesp () {
		
		 TrackingInfo api = new TrackingInfo();
	     Response response = api.getTrackingInfoResponse();
		 System.out.println("===== API RESPONSE =====");
	        response.prettyPrint();
		 		 
		 //Validate the status code
        Assert.assertEquals(response.getStatusCode(), 200);
                      
        //Validate array size
        int driverCount = response.jsonPath().getList("$").size();
        Assert.assertTrue(driverCount > 0, "Vehicle list should not be empty");
        
        JsonPath jsonPath = response.jsonPath();
        int totalRecords = jsonPath.getInt("size()");  // Gets array length
              
        
        //Validate each objects in array
        for(int i = 0; i < totalRecords; i++) {
     
        	    String plateNo = jsonPath.getString("[%d].plateNo".formatted(i));
        	    String driverName = jsonPath.getString("[%d].driverName".formatted(i));
        	    String location = jsonPath.getString("[%d].location".formatted(i));
        	    Double lat = jsonPath.getDouble("[%d].lat".formatted(i));
        	    String lastUpdated = jsonPath.getString("[%d].lastUpdated".formatted(i));
        	    String imageURL = jsonPath.getString("[%d].imageURL".formatted(i));
        	    
        	    Assert.assertNotNull(plateNo, "plateNo null at index: " + i);
        	    Assert.assertNotNull(driverName, "driverName null at index: " + i);
        	    Assert.assertNotNull(location, "location null at index: " + i);
        	    Assert.assertNotNull(lat, "lat null at index: " + i);
        	    Assert.assertNotNull(lastUpdated, "lastUpdated null at index: " + i);
        	    Assert.assertNotNull(imageURL, "imageURL null at index: " + i);
	}
        
}	
	
	
	
}
