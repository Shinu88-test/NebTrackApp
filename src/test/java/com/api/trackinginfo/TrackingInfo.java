package com.api.trackinginfo;

import java.util.ArrayList;
import java.util.List;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import utils.ConfigReader;

public class TrackingInfo {

	
  public TrackingInfo() {
	        // Set base URI from config
	        RestAssured.baseURI = ConfigReader.get("apiBaseUrl");
	    }
	 
  public List<String> extractTrackingInfoFromAPI() {
		 
		 Response response = RestAssured.given()
	                .header("x-api-key", ConfigReader.get("apiKey"))
	                .when()
	                .get(ConfigReader.get("trackingInfoEndpoint"))
	                .then()
	                .statusCode(200)
	                .extract()
	                .response();
		 
		 
		 
		    List<String> apiRecords = new ArrayList<>();

	        List<String> plateNos = response.jsonPath().getList("plateNo");
	        List<String> driverNames = response.jsonPath().getList("driverName");

	        for (int i = 0; i < plateNos.size(); i++) {
	            apiRecords.add(plateNos.get(i).trim() + " | " + driverNames.get(i).trim());
	        }

	        return apiRecords; 
	       
	        
	   	    }
  
  public Response getTrackingInfoResponse() {

      return RestAssured.given()
              .header("x-api-key",ConfigReader.get( "apiKey"))
              .when()
              .get(ConfigReader.get("trackingInfoEndpoint"))
              .then()
              .extract()
              .response();
  }


}
	

