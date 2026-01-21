package com.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base {
	

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    protected WebDriverWait wait;

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void setDriver(WebDriver driverInstance) {
        driver.set(driverInstance);
    }

    @BeforeMethod(alwaysRun = true)
    public void setup() {
    	WebDriverManager.chromedriver().setup();
        WebDriver driverInstance = new ChromeDriver();
        setDriver(driverInstance);

        driverInstance.manage().window().maximize();
        driverInstance.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        wait = new WebDriverWait(driverInstance, Duration.ofSeconds(15));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
    	 WebDriver driverInstance = getDriver();
         if (driverInstance != null) {
             driverInstance.quit();
         }
         driver.remove();
        }
    
}
