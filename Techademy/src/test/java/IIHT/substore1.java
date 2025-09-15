//package pages;
//import java.util.Map;
//import java.io.File;
//import java.text.SimpleDateFormat;
//import java.time.Duration;
//import java.util.Arrays;
//import java.util.Date;
//import java.util.List;
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.io.FileHandler;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class substore_page extends StartupPage {
//
//
//	public substore_page(WebDriver driver) {
//		super(driver);
//	}
//
//	// test 1.1
//
//	public boolean loginToHealthAppByGivenValidCredetial(Map<String, String> expectedData) throws Exception {
//		try {
//			WebElement u = driver.findElement(By.id("username_id"));
//			((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid green'", u);
//			Thread.sleep(150);
//			u.sendKeys(expectedData.get("username"));
//			WebElement p = driver.findElement(By.xpath("//input[@id='password']"));
//			((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid green'", p);
//			Thread.sleep(150);
//			p.sendKeys(expectedData.get("password"));
//			WebElement btn = driver.findElement(By.xpath("//button[@id='login']"));
//			((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid blue'", btn);
//			Thread.sleep(150);
//			btn.click();
//			return true;
//		} catch (Exception e) {
//			throw e;
//		}
//
//	}
//
//	// test 1.2
//
//	public boolean scrollDownAndClickSubstoreTab() throws Exception {
//		try {
//			WebElement tab = driver.findElement(By.xpath("//a[@href='#/WardSupply']"));
//			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);window.scrollBy(0,-50);",
//					tab);
//			((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid blue'", tab);
//			Thread.sleep(150);
//			tab.click();
//			new WebDriverWait(driver, Duration.ofSeconds(30)).until(ExpectedConditions.urlContains("WardSupply"));
//			return true;
//		} catch (Exception e) {
//			throw e;
//		}
//	}
//
//	// test 1.3
//
//	public String verifySubstorePageUrl() throws Exception {
//
//		return driver.getCurrentUrl();
//	}
//
//	//test 2
//
//	public boolean clickFourthCounterIfAvailable() throws Exception {
//		try {
//			List<WebElement> elems = driver.findElements(By.xpath("//a[@class='report_list']"));
//			if (elems.size() >= 4)
//				elems.get(3).click();
//			else if (!elems.isEmpty())
//				elems.get(0).click();
//			return true;
//		} catch (Exception e) {
//			throw e;
//		}
//
//	}
//
//	// test 3
//
//	public boolean verifyModuleSignoutHoverText(Map<String, String> substoreExpectedData) throws Exception {
//		try {
//			driver.findElement(By.xpath("//a[contains(text(),'Inventory')]")).click();
//			WebElement e = driver.findElement(By.xpath("//i[contains(@class,'sign-out')]"));
//			new Actions(driver).moveToElement(e).perform();
//			String txt = driver.findElement(By.xpath("//h6[contains(text(),'To change, you can always click here.')]"))
//					.getText();
//			return txt.contains(substoreExpectedData.get("moduleSignOutHoverText"));
//		} catch (Exception e) {
//			throw new Exception("Failed hover text: " + e.getMessage(), e);
//		}
//	}
//
//	// test 4
//
//	public boolean verifySubstoreSubModule(Map<String, String> substoreExpectedData) throws Exception {
//		try {
//			System.out.println("Substore Page URL: " + substoreExpectedData.get("URL"));
//			driver.findElement(By.xpath("//a[contains(text(),'Inventory')]")).click();
//			driver.findElement(By.xpath("//a[contains(text(),'Pharmacy')]")).click();
//			return true;
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return false;
//
//	}
//
//	//test 5
//
//	public boolean subModulePresentInventory() throws Exception {
//		try {
//			driver.findElement(By.xpath("//a[contains(text(),'Inventory')]")).click();
//			List<WebElement> items = driver.findElements(By.xpath("//ul[contains(@class,'nav-tabs')]//li//a"));
//			boolean anyVisible = false;
//			for (WebElement it : items)
//				try {
//					if (it.isDisplayed())
//						anyVisible = true;
//				} catch (Exception ignored) {
//				}
//			return anyVisible;
//		} catch (Exception e) {
//			throw new Exception(e);
//		}
//	}
//
//	//test 6
//
//	public boolean verifyNavigationBetweenSubmodules() throws Exception {
//		try {
//			driver.findElement(By.xpath("//a[contains(text(),'Inventory')]")).click();
//			driver.findElement(By.xpath("//a[contains(text(),'Stock')]")).click();
//			new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.urlContains("Inventory/Stock"));
//			driver.findElement(By.xpath("//a[contains(text(),'Inventory Requisition')]")).click();
//			new WebDriverWait(driver, Duration.ofSeconds(10))
//					.until(ExpectedConditions.urlContains("Inventory/InventoryRequisitionList"));
//			driver.findElement(By.xpath("//a[contains(text(),'Consumption')]")).click();
//			new WebDriverWait(driver, Duration.ofSeconds(10))
//					.until(ExpectedConditions.urlContains("Inventory/Consumption/ConsumptionList"));
//			driver.findElement(By.xpath("//a[contains(text(),'Reports')]")).click();
//			new WebDriverWait(driver, Duration.ofSeconds(10))
//					.until(ExpectedConditions.urlContains("Inventory/Reports"));
//			driver.findElement(By.xpath("//a[contains(text(),'Patient Consumption')]")).click();
//			new WebDriverWait(driver, Duration.ofSeconds(10))
//					.until(ExpectedConditions.urlContains("Inventory/PatientConsumption/PatientConsumptionList"));
//			driver.findElement(By.xpath("//a[contains(text(),'Return')]")).click();
//			new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.urlContains("Inventory/Return"));
//			driver.findElement(By.xpath("//a[contains(text(),'Stock')]")).click();
//			return true;
//		} catch (Exception e) {
//			throw e;
//		}
//	}
//
//	// test 7
//
//	public Boolean takingScreenshotOfTheCurrentPage() throws Exception {
//		try {
//			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//			FileHandler.copy(src, new File(System.getProperty("user.dir") + "/Screenshots/SubStore"
//					+ new SimpleDateFormat("ddMMYYYYHHmmss").format(new Date()) + ".png"));
//			return true;
//		} catch (Exception e) {
//			throw e;
//		}
//	}
//
//	
//	// test 8
//	public boolean verifyIfInventoryReqInputFieldsDropdownsAndCheckboxesAreVisibleOrNot() throws Exception {
//		try {
//			driver.findElement(By.xpath("//a[contains(text(),'Inventory Requisition')]")).click();
//			new WebDriverWait(driver, Duration.ofSeconds(10))
//					.until(ExpectedConditions.urlContains("Inventory/InventoryRequisitionList"));
//			List<By> checks = Arrays.asList(By.xpath(
//					"//button[contains(text(),'First')]|//button[contains(text(),'Previous')]|//button[contains(text(),'Next')]|//button[contains(text(),'Last')]|//button[contains(text(),'OK')]|//button/span[text()='Create Requisition']"),
//					By.id("quickFilterInput"), By.xpath("//i[contains(@class,'icon-favourite')]/.."),
//					By.xpath("//label[contains(text(),'Pending')]/span"),
//					By.xpath("//label[contains(text(),'Complete')]/span"),
//					By.xpath("//label[contains(text(),'Cancelled')]/span"),
//					By.xpath("//label[contains(text(),'Withdrawn')]/span"),
//					By.xpath("//label[contains(text(),'All')]/span"));
//			for (By b : checks) {
//				WebElement el = driver.findElement(b);
//				((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid blue'", el);
//				Thread.sleep(120);
//				if (!el.isDisplayed())
//					throw new Exception("Not visible: " + b.toString());
//			}
//			return true;
//		} catch (Exception e) {
//			throw new Exception(e);
//		}
//	}
//
//	
//	// test 9
//	public String verifyCreateRequisitionButton() throws Exception {
//		try {
//			driver.findElement(By.xpath("//button/span[text()='Create Requisition']")).click();
//			new WebDriverWait(driver, Duration.ofSeconds(10))
//					.until(ExpectedConditions.urlContains("Inventory/InventoryRequisitionItem"));
//			WebElement request = driver.findElement(By.cssSelector("input#save_requisition"));
//			new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(request));
//			WebElement target = driver.findElement(By.xpath("//input[@id='activeInventory']"));
//			target.click();
//			target.sendKeys("General-Inventory");
//			target.sendKeys(Keys.TAB);
//			target.sendKeys(Keys.TAB);
//			WebElement item = driver.findElement(By.xpath("//input[@id='itemName0']"));
//			item.sendKeys("tissue");
//			item.sendKeys(Keys.ENTER);
//			WebElement qty = driver.findElement(By.xpath("//input[@id='qtyip0']"));
//			qty.sendKeys("5");
//			request.click();
//			WebElement msg = driver.findElement(By.xpath(
//					"//p[contains(text(),' success ')]/../p[contains(text(),'Requisition is Generated and Saved')]"));
//			String text = msg.getText();
//			driver.findElement(By.cssSelector("a.close-btn")).click();
//			driver.findElement(By.cssSelector("a[title='Cancel']")).click();
//			return text;
//		} catch (Exception e) {
//			throw new Exception("Failed to create requisition: " + e.getMessage(), e);
//		}
//	}
//}