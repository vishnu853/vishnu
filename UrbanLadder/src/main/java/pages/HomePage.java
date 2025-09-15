package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage 
{
	private WebDriver driver;

    // Locators
    private By logo = By.xpath("//img[@title='Urban Ladder']"); // update if locator differs

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public boolean verifyHomePageLogo() {
        try {
            WebElement logoElement = driver.findElement(logo);
            return logoElement.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getTitleOfHomePage() {
        return driver.getTitle();
    }	
}