package com.screenshots;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import com.utility.Helper;

public class HandlingScreenshots {
	
   public WebDriver driver;
   
   @Test
	public void Screenshots() throws IOException {
	   driver = Helper.startBrowser("Edge");
	   driver.get("https://the-internet.herokuapp.com/javascript_alerts");
	   
	   TakesScreenshot ts = (TakesScreenshot)driver ; 
	   File source = ts.getScreenshotAs(OutputType.FILE);
	   FileUtils.copyFile(source, new File("./ScreenShots/Screenshot.png"));
	   System.out.println("Screenshot Captured");
	   driver.quit();
	   
	   
		
	}

}
