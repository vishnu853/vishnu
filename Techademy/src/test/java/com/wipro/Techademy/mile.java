package com.wipro.Techademy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class mile 
{
	@Test
	public String verifyTitleOfThePage() throws InterruptedException
	{
		
		
		String pageTitle = "";
		try 
		{	
			FirefoxOptions firefoxOptions=new FirefoxOptions();
			WebDriverManager.firefoxdriver().setup();
			WebDriver driver=new FirefoxDriver(firefoxOptions);
			driver.get("https://healthapp.yaksha.com/Home/Index#/");
			Thread.sleep(2000);
	        pageTitle = driver.getTitle();
	        System.out.println("Title of the page is: " + pageTitle);
		} 
		catch (Exception e) 
		{
			throw e;
		}

        return pageTitle;		
    }
}
