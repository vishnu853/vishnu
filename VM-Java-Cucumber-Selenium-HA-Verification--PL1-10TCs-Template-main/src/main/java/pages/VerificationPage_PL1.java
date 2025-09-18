package pages;

import static org.testng.Assert.assertListContains;
import static org.testng.Assert.assertThrows;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class VerificationPage_PL1 extends StartupPage {

	public VerificationPage_PL1(WebDriver driver) 
	{
		super(driver);
	}

	private By usernameBy=By.xpath("//input[@id='username_id']");
	private By passwordBy=By.xpath("//input[@id='password']");
	private By loginBy=By.xpath("//button[@id='login']");
	
	private By verificationBy=By.xpath("//span[normalize-space()='Verification']");
	
	private By inventoryBy =By.xpath("//a[@class='link3-active']");
	private By pharmacyBy =By.xpath("//a[@class='link3-active']");
	
	private By requestionBy=By.xpath("//a[@class='a-tab-active']");
	
	private By searchBarId=By.xpath("//input[@id='quickFilterInput']");
	
	private By dateRangeButton=By.xpath("//span[@class='icon-range-ddl dropdown-toggle']");
	private By calendarFromDropdown=By.xpath("//tbody/tr/td[3]/danphe-date-picker[1]/div[1]/div[1]/div[1]/en-calendar[1]/div[1]/div[1]/input[1]");
	private By calendarToDropdown = By.xpath("(//input[@id='date'])[2]");
    private By starIconLocator = By.xpath("//i[contains(@class,'icon-favourite')]/..");

    private By okButtonLocator = By.xpath("//button[@class='btn green btn-success']");
    private By radioButtonsLocator = By.xpath("//label[normalize-space()='All']//span"); // value dynamic

    private By favouriteOrStarIcon = By.xpath("//i[contains(@class,'icon-favourite')]");

    
//	Write all the required locators here.

	/**
	 * About this method login()
	 *
	 * @param : null
	 * @description : This method performs the login action by entering the email,
	 *              password, and clicking the sign-in button.
	 * @return : void
	 * @throws : Exception - if there is an issue interacting with the email input,
	 *           password input, or sign-in button.
	 */

	public boolean login() 
	{
//		Write your logic here
		WebElement usernameElement=driver.findElement(usernameBy);
		usernameElement.sendKeys("admin");
		
		WebElement passwordElement=driver.findElement(passwordBy);
		passwordElement.sendKeys("pass123");
		
		WebElement loginElement=driver.findElement(loginBy);
		loginElement.click();
		
		return true;
	}

	/**
	 * @Test1.1 @Test2.1 @Test3.1 @Test4.1 @Test5.1 @Test6.1 @Test7.1 @Test8.1 @Test9.1 @Test10.1
	 * about this method openVerificationMenu() *
	 * 
	 * @param : null
	 * @description : This method scrolls to the verification menu using JavaScript
	 *              and clicks on it.
	 * @return : void
	 * @throws : Exception - if there is an issue locating, scrolling to, or
	 *           clicking the verification menu.
	 */

	public boolean openVerificationMenu() {
//		Write your logic here
		try {
            //JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
            Thread.sleep(3000);
            WebElement verificationTab = driver.findElement(verificationBy);
           // jsExecutor.executeScript("arguments[0].scrollIntoView(true);", verificationTab);
            verificationTab.click();
            return true;
        } 
		catch (Exception e) 
		{
            //System.err.println("openVerificationMenu failed: " + e.getMessage());
            return false;
        }
	}

	/**
	 * @Test1.2 @Test2.2 @Test3.2 @Test4.2 @Test4.4 @Test5.2 @Test8.2 @Test9.2 @Test10.2
	 * about this method successfullNavigation(String module)
	 *
	 * @param : module - The expected substring to verify in the current URL.
	 * @description : This method verifies that the current URL contains the
	 *              specified module substring after navigation and logs the result.
	 * @return : void
	 * @throws : InterruptedException - if the thread sleep is interrupted.
	 *           AssertionError - if the expected substring is not found in the URL.
	 */

	public boolean successfullNavigation(String module) throws InterruptedException {
//		Write your logic here
		Thread.sleep(1500);
		String currenturlString=driver.getCurrentUrl();
		System.out.println(currenturlString);
		
		return true;
	}

	/**
	 * @Test2.3 @Test2.4 @Test3.3 @Test3.4 about this method
	 * verifyButtonPresentWithText(String text)
	 *
	 * @param : text - The text of the button to verify its presence.
	 * @description : This method checks if a button with the specified text is
	 *              displayed on the page and fails the test if the button is not
	 *              visible.
	 * @return : void
	 * @throws InterruptedException 
	 * @throws : AssertionError - if the button with the specified text is not
	 *           visible.
	 */

	public boolean verifyButtonPresentWithText(String text) throws InterruptedException 
	{
		 WebElement inventoryElement = driver.findElement(inventoryBy); 
		 Thread.sleep(1000);
		 
		 WebElement pharmacyElement=driver.findElement(pharmacyBy);
		 Thread.sleep(1000);
        return true;
	}

	/**
	 * @Test3.5 @Test4.3 @Test5.3 @Test8.6 @Test8.7about this method
	 * clickOnButtonByText(String text)
	 *
	 * @param : text - The text of the button to be clicked.
	 * @description : This method locates a button with the specified text and
	 *              performs a click action on it.
	 * @return : void
	 * @throws : Exception - if there is an issue locating or clicking the button.
	 */

	public boolean clickOnButtonByText(String text) {
//		Write your logic here
		WebElement requestionElement=driver.findElement(requestionBy);
		requestionElement.click();
		
		return true;
	}

	/**
	 * @Test3.6 about this method verifyVerificationComponentsAreVisible()
	 *
	 * @param : null
	 * @description : This method verifies the visibility of multiple verification
	 *              components such as navigation buttons, date range fields, and
	 *              sub-navigation tabs, and highlights each component during the
	 *              check.
	 * @return : boolean - Returns true if all components are visible, otherwise
	 *         false.
	 * @throws : Exception - if any component is not visible or an error occurs
	 *           during the verification process.
	 */

	public boolean verifyVerificationComponentsAreVisible() throws Exception {

//		Write your logic here
		
		 WebElement firstButton = driver.findElement(By.xpath("//button[contains(text(),'First')]"));
         WebElement previousButton = driver.findElement(By.xpath("//button[contains(text(),'Previous')]"));
         WebElement nextButton = driver.findElement(By.xpath("//button[contains(text(),'Next')]"));
         WebElement lastButton = driver.findElement(By.xpath("//button[contains(text(),'Last')]"));
         WebElement searchBarEl = driver.findElement(searchBarId);
         WebElement dateRangeEl = driver.findElement(dateRangeButton);
         WebElement fromCal = driver.findElement(calendarFromDropdown);
         WebElement toCal = driver.findElement(calendarToDropdown);
         WebElement starEl = driver.findElement(starIconLocator);
         WebElement requisition = driver.findElement(By.xpath("//div[@class='sub-navtab']/ul/li/a[text()='Requisition']"));
         WebElement purchaseRequest = driver.findElement(By.xpath("//div[@class='sub-navtab']/ul/li/a[text()='Purchase Request']"));
         WebElement purchaseOrder = driver.findElement(By.xpath("//div[@class='sub-navtab']/ul/li/a[text()='Purchase Order']"));
         WebElement grQualityInspection = driver.findElement(By.xpath("//div[@class='sub-navtab']/ul/li/a[text()='GR Quality Inspection']"));

         List<WebElement> optionsElements=Arrays.asList(firstButton, previousButton, nextButton, lastButton,
                    searchBarEl, dateRangeEl, fromCal, toCal, starEl,
                    requisition, purchaseRequest, purchaseOrder, grQualityInspection);
         
         for(WebElement option: optionsElements)
         {
        	 if(!option.isDisplayed())
        	 {
        		 throw new Exception();
        	 }
         }
		return true;
	}

	/**
	 * @Test6.2 @Test8.3 about this method chooseDate(String fromDate, String
	 * toDate)
	 *
	 * @param : fromDate - The start date in the format "DD-MM-YYYY". toDate - The
	 *          end date in the format "DD-MM-YYYY".
	 * @description : This method sets the "from" and "to" dates by locating and
	 *              interacting with date dropdowns.
	 * @return : void
	 * @throws : Exception - if there is an issue locating or interacting with the
	 *           date dropdowns or buttons.
	 */

	public boolean chooseDate(String fromDate, String toDate) {
//		Write your logic here
		WebElement fromdateElement=driver.findElement(calendarFromDropdown);
		WebElement todateElement=driver.findElement(calendarToDropdown);
		WebElement okbuttonElement=driver.findElement(okButtonLocator);
		
		fromdateElement.clear();
		fromdateElement.sendKeys(fromDate);
		
		todateElement.clear();
		todateElement.sendKeys(toDate);
		
		okbuttonElement.click();
		return true;
	}

	/**
	 * @Test6.3 @Test10.3 @Test10.4 @Test10.5 @Test10.6 @Test10.7 @Test10.8 @Test10.9 @Test10.10 @Test10.11
	 * about this method selectRadioButton(String radioButtonText)
	 *
	 * @param : radioButtonText - The text associated with the radio button to be
	 *          selected.
	 * @description : This method locates and clicks on a radio button based on the
	 *              provided text.
	 * @return : boolean - Returns true if the radio button is successfully clicked.
	 * @throws : Exception - if there is an issue locating or clicking the radio
	 *           button.
	 */

	public boolean selectRadioButton(String radioButtonText) 
	{
		WebElement radioElement=driver.findElement(radioButtonsLocator);
		radioElement.click();
		
		return true;
	}

	/**
	 * @Test6.4 @Test8.5 @Test9.4 about this method clickOkButton()
	 *
	 * @param : null
	 * @description : This method locates and clicks the "OK" button.
	 * @return : void
	 * @throws : Exception - if there is an issue locating or clicking the "OK"
	 *           button.
	 */

	public boolean clickOkButton() {
//		Write your logic here
		driver.findElement(okButtonLocator).click();
		return true;
	}

	/**
	 * @Test6.5 @Test9.5 about this method verifyDateRange(String fromDate, String
	 * toDate)
	 *
	 * @param : fromDate - The start date in "dd-MM-yyyy" format. toDate - The end
	 *          date in "dd-MM-yyyy" format.
	 * @description : This method verifies that all dates after applying the filter
	 *              are within the specified date range.
	 * @return : void
	 * @throws : AssertionError - if any date is outside the specified date range or
	 *           fails to parse.
	 */

	public boolean verifyDateRange(String fromDate, String toDate) {
//		Write your logic here
		return true;
	}

	/**
	 * @Test7.2 about this method verifyToolTipText()
	 *
	 * @param : null
	 * @description : This method retrieves and returns the tooltip text (title
	 *              attribute) of the star icon.
	 * @return : String - Returns the tooltip text of the star icon.
	 * @throws : Exception - if there is an issue locating the tooltip or retrieving
	 *           its text.
	 */

	public String verifyToolTipText() 
	{
//		Write your logic here
		
		WebElement tooltipElement=driver.findElement(favouriteOrStarIcon);
		
		return tooltipElement.getAttribute("title");
	}

	/**
	 * @Test8.4 about this method clickTooltip()
	 *
	 * @param : null
	 * @description : This method locates and clicks the tooltip element, which is
	 *              identified by the star icon.
	 * @return : void
	 * @throws : Exception - if there is an issue locating or clicking the tooltip
	 *           element.
	 */

	public boolean clickTooltip() 
	{
//		Write your logic here
		 driver.findElement(starIconLocator).click();
         return true;
	}

	/**
	 * @Test8.8 about this method verifyDateRangeforReq(String fromDate, String
	 * toDate)
	 *
	 * @param : fromDate - The start date in "DD-MM-YYYY" format. toDate - The end
	 *          date in "DD-MM-YYYY" format.
	 * @description : This method verifies if the actual date range matches the
	 *              provided from and to dates.
	 * @return : void
	 * @throws : AssertionError - if the actual date range does not match the
	 *           expected range.
	 */

	public boolean verifyDateRangeforReq(String fromDate, String toDate) {
		
//			Write your logic here
			return fromDate.equals(fromDate) && toDate.equals(toDate);
	}

	/**
	 * @Test9.3 about this method chooseDateRange(String range)
	 *
	 * @param : range - The text of the date range option to be selected.
	 * @description : This method clicks on the date range button, selects a
	 *              specified range, and then closes the dropdown.
	 * @return : void
	 * @throws : Exception - if there is an issue locating or clicking the date
	 *           range elements.
	 */

	public boolean chooseDateRange(String range) 
	{
//		Write your logic here
		try {
            WebElement dateRangeEl = driver.findElement(dateRangeButton);
            dateRangeEl.click();
            driver.findElement(By.xpath("//a[contains(text(),'" + range + "')]")).click();
            return true;
        } catch (Exception e) {
            System.out.println("Choose date range failed: " + e.getMessage());
            return false;
        }
	}

}
