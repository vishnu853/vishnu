package coreUtilities.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CommonEvents 
{
	public WebDriver driver;

	public CommonEvents(WebDriver driver) 
	{
		this.driver=driver; 
	}
	
	public CommonEvents navigateTo(String url) throws Exception
	{
		if(url!=null)
			driver.navigate().to(url);
		else
			throw new Exception("URL value should not be null");
		return new CommonEvents(driver);
	}

	public CommonEvents highlight(WebElement element)
	{
		JavascriptExecutor jse = (JavascriptExecutor) driver;

		// Add the highlight
		jse.executeScript("arguments[0].setAttribute('style', 'border: solid 5px blue');", element);

		try {
			// Wait for a specified time (e.g., 500 milliseconds)
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Remove the highlight
		jse.executeScript("arguments[0].setAttribute('style', '');", element);

		return new CommonEvents(driver);
	}
	
	public WebElement findElement(By locator) 
	{
		return driver.findElement(locator);
	}
	
	public String getAttribute(By by, String attributeName)
	{
		return getWebElement(by).getAttribute(attributeName);
	}
	public WebElement getWebElement(By by)
	{
		return driver.findElement(by);
	}

	
	
}
