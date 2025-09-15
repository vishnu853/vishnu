package IIHT;

import java.util.Map;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FormManagement  
{
    public SoftAssert softAssert;
    WebDriver driver;

    // Constructor
//    public FormManagement(WebDriver driver) {
//        super(driver);
//        this.driver = driver;
//    }

    // Locators
    By switchToNavigationMenu = By.xpath("//a[contains(text() , 'SwitchTo')]");
    By alertPopup = By.xpath("//a[contains(text() , 'Alerts')]");
    By buttonToDisplayAnAlertBox = By.xpath("//button[contains(text() , 'click the button to display an  alert box:')]");
    By registerNavigationMenu = By.xpath("//a[contains(text() , 'Register')]");
    By firstNameTextbox = By.xpath("//input[@placeholder='First Name']");
    By lastNameTextbox = By.xpath("//input[@placeholder='Last Name']");
    By addressInputAreabox = By.xpath("//textarea[@ng-model='Adress']");
    By emailAddressTextbox = By.xpath("//input[@type='email']");
    By phoneNumberTextbox = By.xpath("//input[@type='tel']");
    By maleRadioButton = By.xpath("//input[@value='Male']");
    By feMaleRadioButton = By.xpath("//input[@value='FeMale']");
    By cricketCheckBox = By.xpath("//input[@value='Cricket']");
    By moviesCheckBox = By.xpath("//input[@value='Movies']");
    By hockeyCheckBox = By.xpath("//input[@value='Hockey']");
    By clickOnCountryDropdown = By.xpath("//span[@role='combobox']");
    By selectCountryAustralia = By.xpath("//li[contains(text(), 'Australia')]");
    By selectCountryBangladesh = By.xpath("//li[contains(text(), 'Bangladesh')]");
    By selectCountryDenmark = By.xpath("//li[contains(text(), 'Denmark')]");
    By selectCountryHongKong = By.xpath("//li[contains(text(), 'Hong Kong')]");
    By selectCountryIndia = By.xpath("//li[contains(text(), 'India')]");
    By selectCountryJapan = By.xpath("//li[contains(text(), 'Japan')]");
    By selectYear = By.xpath("//select[@placeholder='Year']");
    By selectMonth = By.xpath("//select[@placeholder='Month']");
    By selectDate = By.xpath("//select[@placeholder='Day']");

    // Methods

    @Test
    public String validateTitleOfHomePage() 
    {
    	FirefoxOptions firefoxOptions=new FirefoxOptions();
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver(firefoxOptions);
		driver.get("https://demo.automationtesting.in/Register.html");
		
		String title="";
		title = driver.getTitle();
		System.out.println("Title: " + title);
	    Assert.assertNotNull(title);
	    
	    driver.quit();
	    return title;
    }

//    @Test
//    public String clickOnSwitchToAlertandValidateTitleOfPage() {
//        driver.findElement(switchToNavigationMenu).click();
//        driver.findElement(alertPopup).click();
//        return driver.getTitle();
//    }
//
//    public String handleAlertsPopupAndValidateTheTextInsideAnAlertsPopup() {
//        driver.findElement(buttonToDisplayAnAlertBox).click();
//        Alert alert = driver.switchTo().alert();
//        String alertPopUpMessage = alert.getText();
//        alert.accept();
//        return alertPopUpMessage;
//    }
//
//    public boolean clickOnRegisterLinkandFillTheForms(Map<String, String> expectedData) {
//        driver.findElement(registerNavigationMenu).click();
//        driver.findElement(firstNameTextbox).sendKeys(expectedData.get("firstName"));
//        driver.findElement(lastNameTextbox).sendKeys(expectedData.get("lastName"));
//        driver.findElement(addressInputAreabox).sendKeys(expectedData.get("adds"));
//        driver.findElement(emailAddressTextbox).sendKeys(expectedData.get("emaiI"));
//        driver.findElement(phoneNumberTextbox).sendKeys(expectedData.get("phoneNo"));
//
//        driver.findElement(maleRadioButton).click();
//        driver.findElement(cricketCheckBox).click();
//        driver.findElement(moviesCheckBox).click();
//        driver.findElement(hockeyCheckBox).click();
//
//        return driver.findElement(firstNameTextbox).getAttribute("value").equals(expectedData.get("firstName"))
//            && driver.findElement(lastNameTextbox).getAttribute("value").equals(expectedData.get("lastName"))
//            && driver.findElement(addressInputAreabox).getAttribute("value").equals(expectedData.get("adds"))
//            && driver.findElement(emailAddressTextbox).getAttribute("value").equals(expectedData.get("emaiI"))
//            && driver.findElement(phoneNumberTextbox).getAttribute("value").equals(expectedData.get("phoneNo"))
//            && driver.findElement(maleRadioButton).isSelected()
//            && driver.findElement(cricketCheckBox).isSelected()
//            && driver.findElement(moviesCheckBox).isSelected()
//            && driver.findElement(hockeyCheckBox).isSelected();
//    }
//
//    public boolean clickOnSelectCountryAndSelectEachCountry() {
//        driver.findElement(clickOnCountryDropdown).click();
//        driver.findElement(selectCountryBangladesh).click();
//        boolean isBangladeshSelected = driver.findElement(clickOnCountryDropdown).getText().equals("Bangladesh");
//
//        driver.findElement(clickOnCountryDropdown).click();
//        driver.findElement(selectCountryDenmark).click();
//        boolean isDenmarkSelected = driver.findElement(clickOnCountryDropdown).getText().equals("Denmark");
//
//        driver.findElement(clickOnCountryDropdown).click();
//        driver.findElement(selectCountryHongKong).click();
//        boolean isHongKongSelected = driver.findElement(clickOnCountryDropdown).getText().equals("Hong Kong");
//
//        driver.findElement(clickOnCountryDropdown).click();
//        driver.findElement(selectCountryAustralia).click();
//        boolean isAustraliaSelected = driver.findElement(clickOnCountryDropdown).getText().equals("Australia");
//
//        return isBangladeshSelected && isDenmarkSelected && isHongKongSelected && isAustraliaSelected;
//    }
//
//    public String selectAustraliaInCountryDrpdownAndValidate() {
//        driver.findElement(clickOnCountryDropdown).click();
//        driver.findElement(selectCountryAustralia).click();
//        return driver.findElement(clickOnCountryDropdown).getText();
//    }
//
//    public boolean checkUncheckCheckBoxAndValidateThatCheckBox() {
//        WebElement cricket = driver.findElement(cricketCheckBox);
//        WebElement movies = driver.findElement(moviesCheckBox);
//        WebElement hockey = driver.findElement(hockeyCheckBox);
//
//        if (!cricket.isSelected()) cricket.click();
//        if (!movies.isSelected()) movies.click();
//        if (!hockey.isSelected()) hockey.click();
//
//        return cricket.isSelected() && movies.isSelected() && hockey.isSelected();
//    }
//
//    public boolean selectRadioButtonvalidateRadioButtonOptionIsSelectable() {
//        WebElement male = driver.findElement(maleRadioButton);
//        WebElement female = driver.findElement(feMaleRadioButton);
//
//        male.click();
//        boolean maleSelected = male.isSelected() && !female.isSelected();
//
//        female.click();
//        boolean femaleSelected = female.isSelected() && !male.isSelected();
//
//        return maleSelected && femaleSelected;
//    }
//
//    public boolean selectYearMonthDate() {
//        WebElement selectYeardropdown = driver.findElement(selectYear);
//        Select year = new Select(selectYeardropdown);
//        year.selectByValue("1996");
//
//        WebElement selectMonthdropdown = driver.findElement(selectMonth);
//        Select month = new Select(selectMonthdropdown);
//        month.selectByVisibleText("June");
//
//        WebElement selectDatedropdown = driver.findElement(selectDate);
//        Select date = new Select(selectDatedropdown);
//        date.selectByValue("25");
//
//        return selectYeardropdown.isDisplayed() && selectMonthdropdown.isDisplayed() && selectDatedropdown.isDisplayed();
//    }
}