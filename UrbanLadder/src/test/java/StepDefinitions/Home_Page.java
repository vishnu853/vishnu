package StepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.HomePage;
import utils.DriverFactory;

public class Home_Page 
{
	WebDriver driver = DriverFactory.getDriver();
	HomePage hp = new HomePage(driver);
	
	@Given("I am on the homepage of Urban Ladder.")
	public void i_am_on_the_homepage_of_urban_ladder() 
	{
	    // Write code here that turns the phrase above into concrete actions
		driver.get("https://www.urbanladder.com/");
		Assert.assertEquals(hp.verifyHomePageLogo(), true);
	}

	@Then("The page title should contain {string}.")
	public void the_page_title_should_contain(String string) 
	{
	    // Write code here that turns the phrase above into concrete actions
		Assert.assertEquals(hp.getTitleOfHomePage().contains(expectedPageTitle), true);
	}

}
