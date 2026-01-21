package com.pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.base.Base;

public class Home {
	
By loadbutton = By.xpath("//button[@id=\"loadBtn\"]");
By listContainer =By.id("listContainer");
By listitem = By.xpath("//div[@class='card']");

// WebDriver instances
//private WebDriver driver;
private WebDriverWait wait;


// Constructor - Initialize WebDriver and Wait
public Home() {
       
        this.wait = new WebDriverWait(Base.getDriver(), Duration.ofMinutes(1));
 }



public void clickonLoadBtn() {
		
   	Base.getDriver().findElement(loadbutton).click();
    wait.until(ExpectedConditions.visibilityOfElementLocated(listContainer));
	
}

public List<String> getUIRecords() {
	
	 List<String> uiRecords = new ArrayList<>();
     List<WebElement> elements = Base.getDriver().findElements(listitem);
     
     System.out.println("Total elements found: " + elements.size());
     
     for (WebElement element :elements  ) {
    	 
    	 String[] lines = element.getText().split("\\r?\\n");

         String plateNo = lines[0].trim();       // First line is plateNo
         String driverName = lines[1].trim();    // Second line is driverName

         uiRecords.add(plateNo + " | " + driverName);
     }
	return uiRecords;

  }





}
