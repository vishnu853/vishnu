package IIHT;

import java.util.Map;

import org.openqa.selenium.By;

public class ub
{
	By usernameTextfield=By.id("username_id");
	By usernameTextbox = By.xpath("//input[@id='username_id']");
	By passwordTextbox = By.xpath("//input[@id='password']");
	By signInButton = By.xpath("//button[@id='login']");
	
	By registeredPatientTextElement = By.xpath("//p[contains(text(), 'Registered Patient')]");
	By dispensaryModule = By.xpath("//span[.='Dispensary']");
	By dispensaryToggle = By.xpath("//span[@data-target='#Dispensary']");	
	By PrescriptionSubModule = By.xpath("//span[.='Prescription']");
	By saleSubModule = By.xpath("//span[.='Sale']");
	By stockSubModule = By.xpath("//span[.='Stock']");
	By counterSubModule = By.xpath("//span[.='Counter']");
	By reportsSubModule = By.xpath("//span[.='Reports']");
	By patientConsumptionSubModule = By.xpath("//span[.='Patient Consumption']");
	By morningCounter = By.xpath("(//div[@class='counter-item'])[1]");
	By eveningCounter = By.xpath("(//div[@class='counter-item'])[2]");
	By nightCounter = By.xpath("(//div[@class='counter-item'])[3]");
	
	By counterSelection = By.xpath("");
	By saleTab = By.xpath(" ");
	By saleListTab = By.xpath(" ");
	By returnFromCustomerTab = By.xpath(" ");
	By returnSaleListTab = By.xpath(" ");
	By provisionalBillsTab = By.xpath(" ");
	By settlementTab = By.xpath(" ");
	By ProvisionalReturnTab = By.xpath(" ");
	By addNewPatientPopup = By.xpath(" ");
	By okButton = By.xpath(" ");
	By errorMeesageInFirstNameTextField = By.xpath(" ");
	By addNewPatientPageTitle = By.xpath(" ");
	By patientConsuptionTab = By.xpath(" ");
	By newConsuptionButton = By.xpath(" ");
	By saveConsuptionButton = By.id(" ");
	By confirmMessage = By.xpath(" ");
	By confirmButton = By.id(" ");
	By newConsumptionEntryPageCancelButton = By.xpath(" ");
	By filterByStoreDropdown = By.id(" ");

	By firstNameTextFieldInAddNewPatient = By.id(" ");
	By middleNameTextFieldInAddNewPatient = By.id(" ");
	By lastNameTextFieldInAddNewPatient = By.id(" ");
	By ageTextFieldInAddNewPatient = By.id(" ");
	By contactNumberTextFieldInAddNewPatient = By.id(" ");
	By XButton = By.xpath(" ");
	By lastButtonInstockSubModule = By.xpath(" ");
	By totalStockValueText = By.xpath(" ");

	By printInvoiceButtonElement = By.xpath(" ");
	By discardButtonElement = By.xpath(" ");
	By invoiceHistoryTextElement = By.xpath(" ");
	By creditLimitsAndBalancesTextElement = By.xpath(" ");

	By storeDropdownElement = By.xpath(" ");
	By totalStockValueOfAllStockElement = By.xpath(" ");

	By requisitionsLinkElement = By.xpath(" ");
	By createRequisitionsButtonElement = By.xpath(" ");	
	By mainDispensaryOption = By.xpath(" ");
	By mainStoreOption = By.xpath(" ");
	By requisitionSubModule = By.xpath(" ");
	By createRequisitionButton = By.xpath(" ");
	By itemNameTextfield=By.id(" ");
	By cancelButton = By.xpath(" ");
	By viewButton = By.xpath(" ");	
	By medicineNameField = By.xpath(" ");
	By printButton = By.xpath(" ");
	By requisitionsListButton = By.xpath(" ");
	By RequisitionPageTitle = By.xpath(" ");
	By socialServiceModule = By.xpath(" ");	
	By registerNewSSUPatientButton = By.xpath(" ");
	By addressTextField = By.id(" ");
	By xButton = By.xpath(" ");
	By procurementModule = By.xpath(" ");
	By settingsTab = By.xpath(" ");
	By invoiceHeadersSubTab = By.xpath(" ");
	By addNewInvoiceHeaderButton = By.xpath(" ");
	By chooseFileButton = By.id(" ");

	By shortCutKeysArrowIconElement = By.xpath(" ");
	By salesPageTooltipsValueElement = By.xpath(" ");
	By dispensarySalesNavigationMenuElement = By.xpath(" ");

	By appointmentTab=By.xpath(" ");
	By keyboardButton=By.xpath(" ");
	By tooltip=By.xpath(" ");
	By countryDropdownByElement = By.xpath(" ");
	By dispensarySaleTabElement = By.xpath(" ");

	By patientSearchTextBoxElement = By.xpath(" ");
	By listOfpatientlElement = By.xpath(" ");

	By operationTheatreNavMenuElement = By.xpath(" ");
	By newOtBookingButtonElement = By.xpath(" ");
	By addNewOtButtonElement = By.xpath(" ");
	By addInvoiceHeaderCloseButtonElement = By.xpath(" ");

	By othersChargesTab = By.xpath(" ");
	By addOtherChargesButton = By.xpath(" ");
	By isVATApplicableCheckBox = By.xpath(" ");
	By isActiveCheckBox = By.xpath(" ");
	By isDefaultCheckBox = By.xpath(" ");
	By bookingOTSchedulePageCloseButtonElement = By.xpath(" ");
	By procurementModuleSettingTabElement = By.xpath(" ");
	By addOtherChargesCloseButtonElement = By.xpath(" ");
	By requisitionTab = By.xpath(" ");
	By addRequisitionsPageName = By.xpath(" ");
	By plusIcon = By.xpath(" ");
	By itemNameTextField = By.id(" ");
	By quantityTextField = By.id(" ");
	By remarkTextField = By.id(" ");
	By cancelButtonInAddRequisition = By.xpath(" ");
	By viewIconiconOfRecentlyCreatedDocument = By.xpath(" ");
	By requisitionDetailsPrintPageName = By.xpath(" ");	
	By medicineName = By.xpath(" ");
	By closeButton = By.xpath(" ");


	public boolean loginToHealthAppByGivenValidCredetial(Map<String, String> expectedData) throws Exception 
	{
		
		return false;
	}
}
