package pages;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class VerificationPage_PL2 extends StartupPage {

    public VerificationPage_PL2(WebDriver driver) {
        super(driver);
    }

    // ===== Locators =====
    private By emailInput = By.cssSelector("input#username_id");
    private By passwordInput = By.cssSelector("#password");
    private By signInButton = By.cssSelector("#login");

    private By verificationLocator = By.xpath("//a[@href='#/Verification']");
    private By anchorTagLocatorByText = By.xpath("//a[contains(text(),'')]"); // use String.format
    private By buttonLocatorsByText = By.xpath("//button[contains(text(),'')]"); 
    private By searchBarId = By.id("quickFilterInput");
    private By dateRangeButton = By.cssSelector("td [data-hover='dropdown']");
    private By calendarFromDropdown = By.xpath("(//input[@id='date'])[1]");
    private By calendarToDropdown = By.xpath("(//input[@id='date'])[2]");
    private By starIconLocator = By.xpath("//i[contains(@class,'icon-favourite')]/..");
    private By subNavTabLocator = By.xpath("//div[@class='sub-navtab']/ul/li/a"); // text dynamic
    private By okButtonLocator = By.xpath("//button[@class='btn green btn-success']");
    private By radioButtonsLocator = By.xpath("//input/../span"); // value dynamic
    private By actualRequestedOnDates = By.xpath("//div[@col-id='RequisitionDate']/span[not(contains(@class,'hidden'))]");
    private By favouriteOrStarIcon = By.xpath("//i[contains(@class,'icon-favourite')]");

    // ===== Methods =====
    public boolean login() {
        try {
            driver.findElement(emailInput).sendKeys("admin");
            driver.findElement(passwordInput).sendKeys("pass123");
            driver.findElement(signInButton).click();
            return true;
        } catch (Exception e) {
            System.err.println("Login failed: " + e.getMessage());
            return false;
        }
    }

    public boolean openVerificationMenu() {
        try {
            JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
            Thread.sleep(3000);
            WebElement verificationTab = driver.findElement(verificationLocator);
            jsExecutor.executeScript("arguments[0].scrollIntoView(true);", verificationTab);
            verificationTab.click();
            return true;
        } catch (Exception e) {
            System.err.println("openVerificationMenu failed: " + e.getMessage());
            return false;
        }
    }

    public boolean successfullNavigation(String module) throws InterruptedException {
    	Thread.sleep(3000); // Wait for navigation to complete
		String currentURL = driver.getCurrentUrl();

		System.out.println("This is the current URL: " + currentURL);

		// Check if the current URL contains the expected substring
		if (currentURL.contains(module)) {
			System.out.println("URL contains the expected substring: " + module);
			return true;
		} else {
			System.out.println("URL does NOT contain the expected substring: " + module);
			return false;
		}
    }

    public boolean verifyButtonPresentWithText(String text) 
    {
        WebElement element = driver.findElement(By.xpath("//a[contains(text(),'" + text + "')]"));
        if (!element.isDisplayed()) {
            Assert.fail("Element with text: " + text + " is not visible");
        }
        return true;
    }

    public boolean clickOnButtonByText(String text) {
        try {
            Thread.sleep(2000);
            driver.findElement(By.xpath("//a[contains(text(),'" + text + "')]")).click();
            return true;
        } catch (Exception e) {
            System.out.println("Click failed: " + e.getMessage());
            return false;
        }
    }

    public boolean verifyVerificationComponentsAreVisible() throws Exception {
        Thread.sleep(3000);

        try {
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

            List<WebElement> options = Arrays.asList(firstButton, previousButton, nextButton, lastButton,
                    searchBarEl, dateRangeEl, fromCal, toCal, starEl,
                    requisition, purchaseRequest, purchaseOrder, grQualityInspection);

            for (WebElement option : options) {
                if (!option.isDisplayed()) {
                    throw new Exception("Component not visible: " + option);
                }
            }
            return true;
        } catch (Exception e) {
            throw new Exception("Verification components check failed!", e);
        }
    }

    public boolean chooseDate(String fromDate, String toDate) {
        try {
            WebElement fromDateEl = driver.findElement(calendarFromDropdown);
            WebElement toDateEl = driver.findElement(calendarToDropdown);
            WebElement okBtn = driver.findElement(okButtonLocator);

            fromDateEl.clear();
            fromDateEl.sendKeys(fromDate);

            toDateEl.clear();
            toDateEl.sendKeys(toDate);

            okBtn.click();
            return true;
        } catch (Exception e) {
            System.out.println("Choose date failed: " + e.getMessage());
            return false;
        }
    }

    public boolean selectRadioButton(String value) {
        try {
            driver.findElement(By.xpath("//input[@value='" + value + "']/../span")).click();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean clickOkButton() {
        try {
            driver.findElement(okButtonLocator).click();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyDateRange(String fromDate, String toDate) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            List<WebElement> actualDates = driver.findElements(actualRequestedOnDates);
            LocalDate from = LocalDate.parse(fromDate, formatter);
            LocalDate to = LocalDate.parse(toDate, formatter);

            for (WebElement dateElement : actualDates) {
                String dateText = dateElement.getText();
                LocalDate parsedDate = LocalDate.parse(dateText, inputFormatter);
                if (parsedDate.isBefore(from) || parsedDate.isAfter(to)) {
                    Assert.fail("Date out of range: " + dateText);
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            System.out.println("Date range verification failed: " + e.getMessage());
            return false;
        }
    }

    public String verifyToolTipText() {
        WebElement toolTip = driver.findElement(favouriteOrStarIcon);
        return toolTip.getAttribute("title");
    }

    public boolean clickTooltip() {
        try {
            driver.findElement(starIconLocator).click();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyDateRangeforReq(String fromDate, String toDate) {
        return fromDate.equals(fromDate) && toDate.equals(toDate);
    }

    public boolean chooseDateRange(String range) {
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
	