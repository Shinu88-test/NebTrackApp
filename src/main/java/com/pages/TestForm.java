package com.pages;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.base.Base;

public class TestForm {
		
By PageTitle = By.xpath("//h2[@id=\"appTitle\"]");
By ConfirmPage = By.xpath("//h3[@id=\"page2Title\"]");
By SuccessPage = By.xpath("//h3[@id=\"page3Title\"]");
By FullName = By.xpath("//input[@id=\"fullName\"]");
By Email = By.xpath("//input[@id=\"email\"]");
By Age= By.xpath("//input[@id=\"age\"]");
By Country = By.xpath("//select[@id=\"country\"]");
By Phone = By.xpath("//input[@id=\"phone\"]");
By NextBtn = By.xpath("//button[@id=\"btnNext\"]");
By Termschkbox = By.xpath("//input[@id=\"terms\"]");
By Submit = By.xpath("//button[@id=\"btnSubmit\"]");
By Back = By.xpath("//button[@id=\"btnBack\"]");
By Finaldata = By.xpath("//div[@id=\"finalData\"]");
By ResetBtn = By.xpath("//button[@id=\"btnReset\"]");
By errorMsg = By.id("page1Error");

//WebDriver instances
//private WebDriver driver;
private WebDriverWait wait;

//Constructor - Initialize WebDriver and Wait

public TestForm() {
   
     this.wait = new WebDriverWait(Base.getDriver(), Duration.ofSeconds(30));
}





public String getPageTitle() {
    return Base.getDriver().findElement(PageTitle).getText();
}

public void enterFullName(String name) {
	Base.getDriver().findElement(FullName).sendKeys(name);
}
public void clearFullName() {
	Base.getDriver().findElement(FullName).clear();
}

public void enterEmail(String email) {
	Base.getDriver().findElement(Email).sendKeys(email);
}
public void clearEmail() {
	Base.getDriver().findElement(Email).clear();
}

public void enterAge(String age) {
	Base.getDriver().findElement(Age).sendKeys(age);
}
public void clearAge() {
	Base.getDriver().findElement(Age).clear();
}
public void selectCountry() {
	Select select = new Select(Base.getDriver().findElement(Country));
	List<WebElement> options = select.getOptions();

	    // Ignore first option if it's placeholder like "Select Country"
	    int startIndex = options.get(0).getText().contains("Select") ? 1 : 0;

	    Random random = new Random();
	    int randomIndex = random.nextInt(options.size() - startIndex) + startIndex;

	    select.selectByIndex(randomIndex);
}

public void enterPhone(String phone) {
	Base.getDriver().findElement(Phone).sendKeys(phone);
}

public void clearPhone() {
	Base.getDriver().findElement(Phone).clear();
}
public void clickNext() {
	Base.getDriver().findElement(NextBtn).click();
}

public boolean isTermsDisplayed() {
    return Base.getDriver().findElement(Termschkbox).isDisplayed();
}
public void checkTerms() {
	Base.getDriver().findElement(Termschkbox).click();
}

public void clickSubmit() {
	Base.getDriver().findElement(Submit).click();
}

public void clickBack() {
	Base.getDriver().findElement(Back).click();
}

public String getConfirmPageTitle() {
    return Base.getDriver().findElement(ConfirmPage).getText();
}

public String getSuccessPageTitle() {
    return Base.getDriver().findElement(SuccessPage).getText();
}

public String getFinalData() {
    return Base.getDriver().findElement(Finaldata).getText();
}

public void clickReset() {
	 Base.getDriver().findElement(ResetBtn).click();
}
public String getErrorMsg() {
    return Base.getDriver().findElement(errorMsg).getText();
}	
}








