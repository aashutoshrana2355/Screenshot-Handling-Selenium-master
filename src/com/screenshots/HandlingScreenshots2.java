package com.screenshots;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.utility.Helper;
import library.Resuablility;

public class HandlingScreenshots2 {

	public WebDriver driver;
	
	@Test
	public void ssHandling2() {
		
		driver = Helper.startBrowser("Edge");
		driver.get("https://practicetestautomation.com/practice-test-login/");
		Resuablility.ssCaptured(driver,"Beforelogin" );
		 driver.findElement(By.id("username")).sendKeys("student");
         driver.findElement(By.id("password")).sendKeys("Password123");
 
         driver.findElement(By.xpath("//button[@id='submit']")).click();
         Resuablility.ssCaptured(driver,"Afterlogin" );
         System.out.println("Captured by program 2");
		
         
         
         driver.quit();
		
		
	}
	
}
