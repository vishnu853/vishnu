package com.wipro.Techademy;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Milestone2 
{
	@Test(priority = 1)
	public void validateTitleOfHomePage() 
	{
		FirefoxOptions firefoxOptions=new FirefoxOptions();
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver(firefoxOptions);
		driver.get("https://demo.automationtesting.in/Register.html");
		
		String title = driver.getTitle();
		System.out.println("Title: " + title);
	    Assert.assertNotNull(title);
	    
	    driver.quit();
	}
	
	@Test(priority = 2)
    public void clickOnSwitchToAlertAndValidateTitle() 
    {
		FirefoxOptions firefoxOptions=new FirefoxOptions();
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver(firefoxOptions);
		driver.get("https://demo.automationtesting.in/Register.html");
		
		
		WebElement switchToMenu = driver.findElement(By.xpath("//a[contains(text(), 'SwitchTo')]"));
        switchToMenu.click();

        WebElement alertLink = driver.findElement(By.xpath("//a[contains(text(), 'Alerts')]"));
        alertLink.click();

        String title = driver.getTitle();
        System.out.println("Title of Alert Page: " + title);
        Assert.assertTrue(title.contains("Alert"));
        
        driver.quit();
    }
	
    @Test(priority = 3)
    public void handleAlertPopup() throws InterruptedException 
    {
    	FirefoxOptions firefoxOptions=new FirefoxOptions();
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver(firefoxOptions);
		driver.get("https://demo.automationtesting.in/Register.html");
    	
		Thread.sleep(2000);
        WebElement alertButton = driver.findElement(By.xpath("//button[contains(text() , 'click the button to display an  alert box:')]"));
        alertButton.click();

        Alert alert = driver.switchTo().alert();
        Thread.sleep(1000);
        String alertText = alert.getText();
        System.out.println("Alert Message: " + alertText);
        alert.accept();

        Assert.assertNotNull(alertText);
        driver.quit();
    }
    
    @Test(priority = 4)
    public void fillRegisterForm() throws InterruptedException 
    {
    	FirefoxOptions firefoxOptions=new FirefoxOptions();
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver(firefoxOptions);
		driver.get("https://demo.automationtesting.in/Register.html");
        // Sample data
        String firstName = "John";
        String lastName = "Doe";
        String address = "123 Main St";
        String email = "john@example.com";
        String phone = "9876543210";

        driver.findElement(By.xpath("//a[contains(text() , 'Register')]")).click();

        driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys(firstName);
        driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys(lastName);
        driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys(address);
        driver.findElement(By.xpath("//input[@type='email']")).sendKeys(email);
        driver.findElement(By.xpath("//input[@type='tel']")).sendKeys(phone);

        driver.findElement(By.xpath("//input[@value='Male']")).click();
        driver.findElement(By.xpath("//input[@value='Cricket']")).click();
        driver.findElement(By.xpath("//input[@value='Movies']")).click();
        driver.findElement(By.xpath("//input[@value='Hockey']")).click();

        Thread.sleep(1000);

        // Validation (basic check)
        Assert.assertTrue(driver.findElement(By.xpath("//input[@placeholder='First Name']")).getAttribute("value").equals(firstName));
        driver.quit();
    }

    @Test(priority = 5)
    public void selectCountryFromDropdown() throws InterruptedException 
    {
    	FirefoxOptions firefoxOptions=new FirefoxOptions();
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver(firefoxOptions);
		driver.get("https://demo.automationtesting.in/Register.html");
    	
        WebElement dropdown = driver.findElement(By.xpath("//span[@role='combobox']"));
        dropdown.click();
        Thread.sleep(1000);
        
        WebElement country = driver.findElement(By.xpath("//li[contains(text(), 'Australia')]"));
        country.click();
        Thread.sleep(1000);
        
        WebElement selectedCountry = driver.findElement(By.xpath("//span[@role='combobox']"));
        Assert.assertTrue(selectedCountry.getText().contains("Australia"));
        Thread.sleep(2000);
        driver.quit();
    }
    
    @Test(priority =6)
    public void selectYearMonthDate() 
    {
    	FirefoxOptions firefoxOptions=new FirefoxOptions();
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver(firefoxOptions);
		driver.get("https://demo.automationtesting.in/Register.html");
		
        Select year = new Select(driver.findElement(By.xpath("//select[@placeholder='Year']")));
        year.selectByVisibleText("1996");

        Select month = new Select(driver.findElement(By.xpath("//select[@placeholder='Month']")));
        month.selectByVisibleText("June");

        Select date = new Select(driver.findElement(By.xpath("//select[@placeholder='Day']")));
        date.selectByVisibleText("25");

        Assert.assertTrue(driver.findElement(By.xpath("//select[@placeholder='Year']")).isDisplayed());
        driver.quit();
    }

    @Test(priority = 7)
    public void checkAndValidateCheckboxes() throws InterruptedException
    {
    	FirefoxOptions firefoxOptions=new FirefoxOptions();
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver(firefoxOptions);
		driver.get("https://demo.automationtesting.in/Register.html");
    	
        WebElement cricketCheckbox = driver.findElement(By.xpath("//input[@value='Cricket']"));
        //cricketCheckbox.click();
        //Thread.sleep(1000);
        
        WebElement moviesCheckbox = driver.findElement(By.xpath("//input[@value='Movies']"));
        //moviesCheckbox.click();
        // Thread.sleep(1000);

        WebElement hockeyCheckbox = driver.findElement(By.xpath("//input[@value='Hockey']"));
        // hockeyCheckbox.click();
        // Thread.sleep(1000);

        // Select checkboxes if not already selected
        if (!cricketCheckbox.isSelected()) {
            cricketCheckbox.click();
        }

        if (!moviesCheckbox.isSelected()) {
            moviesCheckbox.click();
        }

        if (!hockeyCheckbox.isSelected()) {
            hockeyCheckbox.click();
        }

       // Assertions
        Assert.assertTrue(cricketCheckbox.isSelected(), "Cricket checkbox not selected");
        Assert.assertTrue(moviesCheckbox.isSelected(), "Movies checkbox not selected");
        Assert.assertTrue(hockeyCheckbox.isSelected(), "Hockey checkbox not selected");
        Thread.sleep(2000);
        driver.quit();
    }
    
    @Test(priority = 8)
    public void selectAndValidateRadioButtons() throws InterruptedException 
    {
    	FirefoxOptions firefoxOptions=new FirefoxOptions();
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver(firefoxOptions);
		driver.get("https://demo.automationtesting.in/Register.html");
		
        WebElement maleRadio = driver.findElement(By.xpath("//input[@value='Male']"));
        WebElement femaleRadio = driver.findElement(By.xpath("//input[@value='FeMale']"));

        // Select Male
        maleRadio.click();
        Thread.sleep(1000);
        Assert.assertTrue(maleRadio.isSelected());
        Assert.assertFalse(femaleRadio.isSelected());

        // Now select Female
        femaleRadio.click();
        Thread.sleep(1000);
        Assert.assertTrue(femaleRadio.isSelected());
        Assert.assertFalse(maleRadio.isSelected());
        
        driver.quit();
    }

    @Test
    public void selectMultipleCountries() throws InterruptedException 
    {
    	FirefoxOptions firefoxOptions=new FirefoxOptions();
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver(firefoxOptions);
		driver.get("https://demo.automationtesting.in/Register.html");
		
        String[] countries = {"Bangladesh", "Denmark", "Hong Kong", "Australia"};

        for (String country : countries) 
        {
            WebElement dropdown = driver.findElement(By.xpath("//span[@role='combobox']"));
            dropdown.click();
            Thread.sleep(1000);

            WebElement option = driver.findElement(By.xpath("//li[contains(text(), '" + country + "')]"));
            option.click();
            Thread.sleep(1000);

            WebElement selected = driver.findElement(By.xpath("//span[@role='combobox']"));
            String selectedText = selected.getText();
            System.out.println("Selected Country: " + selectedText);

            Assert.assertTrue(selectedText.contains(country), "Country not selected: " + country);
        }
        driver.quit();
    }




    
	
}
