package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericutillity.SeleniumUtility;

public class CreatingNewLead {
	@FindBy(xpath="//input[@name='firstname']")
	private WebElement firstNameTextFields;
	@FindBy(xpath="//input[@name='lastname']")
	private WebElement lastNameTextFields;
	@FindBy(xpath="//input[@name='company']")
	private WebElement companyTextFields;
	@FindBy(xpath="//select[@name='leadsource']")
	private WebElement leadSourceDropdown;
	@FindBy(xpath="//input[@name='noofemployees']")
	private WebElement noOfEmployeeTextField;
	@FindBy(xpath="//input[@name='mobile']")
	private WebElement mobileTextField;
	@FindBy(xpath="//input[@name='designation']")
	private WebElement titleTextField;
	@FindBy(xpath="//input[@name='email']")
	private WebElement emailTextField;
	@FindBy(xpath="//input[@name='country']")
	private WebElement countryTextField;
	@FindBy(xpath="//input[@name='city']")
	private WebElement cityTextField;
	@FindBy(xpath="//input[@name='state']")
	private WebElement stateTextField;
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	public CreatingNewLead(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getFirstNameTextFields() {
		return firstNameTextFields;
	}

	public WebElement getLastNameTextFields() {
		return lastNameTextFields;
	}

	public WebElement getCompanyTextFields() {
		return companyTextFields;
	}

	public WebElement getLeadSourceDropdown() {
		return leadSourceDropdown;
	}

	public WebElement getNoOfEmployeeTextField() {
		return noOfEmployeeTextField;
	}

	public WebElement getMobileTextField()
 {
		return mobileTextField;
	}

	public WebElement getTitleTextField() {
		return titleTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getCountryTextField() {
		return countryTextField;
	}

	public WebElement getCityTextField() {
		return cityTextField;
	}

	public WebElement getStateTextField() {
		return stateTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}
	public void createNewLead(String fName, String lName,String company)
	{
		getFirstNameTextFields().sendKeys(fName);
		getLastNameTextFields().sendKeys(lName);
		getCompanyTextFields().sendKeys(company);
		getSaveButton().click();
	}
	public void createNewLead( String lName,String company,String leadSource,String noOfEmployees,String mobile)
	{
		
		getLastNameTextFields().sendKeys(lName);
		getCompanyTextFields().sendKeys(company);
		SeleniumUtility sUtil=new SeleniumUtility();
		sUtil.selectOptionByValue(getLeadSourceDropdown(),leadSource );
		getNoOfEmployeeTextField().sendKeys(noOfEmployees);
		getMobileTextField().sendKeys(mobile);
		getSaveButton().click();
		
	}
	public void createNewLead( String lName,String company,String title,String email,String country,String city,String state)
	{
		
		getLastNameTextFields().sendKeys(lName);
		getCompanyTextFields().sendKeys(company);
		getTitleTextField().sendKeys(title);
		getEmailTextField().sendKeys(email);
		getCountryTextField().sendKeys(country);
		getCityTextField().sendKeys(city);
		getStateTextField().sendKeys(state);
		getSaveButton().click();
		
	}
}
