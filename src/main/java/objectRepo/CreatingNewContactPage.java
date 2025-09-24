package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericutillity.SeleniumUtility;

public class CreatingNewContactPage {
	@FindBy(name="firstname")
	private WebElement firstNameTextField;
	
	@FindBy(name="lastname")
	private WebElement lastNameTextField;
	
	 @FindBy(xpath="//input[@name='account_name']")
	 private WebElement organizationTextField;
	 
	 @FindBy(xpath="//input[@name='account_name']/following-sibling::img")
	 private WebElement organizationIcon;
	 
	 @FindBy(xpath="//input[@id='title']")
	 private WebElement titleTextField;
	 
	 @FindBy(xpath="//input[@id='department']")
	 private WebElement departmentTextField;
	 
	 @FindBy(xpath="//input[@id='email']")
	 private WebElement emailTextField;
	 
	 @FindBy(xpath="//input[@id='mobile']")
	 private WebElement mobileTextField;
	 
	 @FindBy(xpath="//input[@id='mailingcity']")
	 private WebElement mailingCityTextField;
	 
	 @FindBy(xpath="//input[@id='mailingstate']")
	 private WebElement mailingStateTextField;
	 
	 @FindBy(xpath="//input[@id='mailingcountry']")
	 private WebElement mailingCountyTextField;
	 
	 @FindBy(xpath="//input[@title='Save [Alt+S]']")
	 private WebElement saveButton;
	 public CreatingNewContactPage(WebDriver driver)
	 {
		 PageFactory.initElements(driver, this);
	 }
	 
	 
	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}
	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}
	public WebElement getOrganizationTextField() {
		return organizationTextField;
	}
	public WebElement getTitleTextField() {
		return titleTextField;
	}
	public WebElement getDepartmentTextField() {
		return departmentTextField;
	}
	public WebElement getEmailTextField() {
		return emailTextField;
	}
	public WebElement getMobileTextField() {
		return mobileTextField;
	}
	public WebElement getMailingCityTextField() {
		return mailingCityTextField;
	}
	public WebElement getMailingStateTextField() {
		return mailingStateTextField;
	}
	public WebElement getMailingCountyTextField() {
		return mailingCountyTextField;
	}
	public WebElement getSaveButton() {
		return saveButton;
	}
	
	  
	public WebElement getOrganizationIcon() {
		return organizationIcon;
	}


	


	/**
	 * This is a buisness library to create new contact
	 * @param fName
	 * @param lName
	 * @param orgName
	 */
	public void createNewContact(WebDriver driver,String fName, String lName)
	{
		getFirstNameTextField().sendKeys(fName);
		getLastNameTextField().sendKeys(lName);
		getOrganizationIcon().click();
		SeleniumUtility sUtil=new SeleniumUtility();
		String parentId=sUtil.getCurrentWindowId(driver);
		sUtil.switchToSecondWindow(driver);
		OragnisationsPage op=new OragnisationsPage(driver);
		op.clickOnOragnizations();
//		sUtil.switchToSecondWindow(driver);
		
		sUtil.switchToWindowBasedOnId(driver, parentId);
		getSaveButton().click();
		
	}
	/**
	 * This is a buisness library to create new contact
	 * @param lName
	 * @param title
	 * @param dept
	 * @param email
	 * @param mobile
	 */
	public void createNewContact( String lName,String title,String dept ,String email,String mobile)
	
	{
		getLastNameTextField().sendKeys(lName);
		getTitleTextField().sendKeys(title);
		getDepartmentTextField().sendKeys(dept);
		getEmailTextField().sendKeys(email);
		getMobileTextField().sendKeys(mobile);
		getSaveButton().click();
	}
	/**
	 * This is a buisness library to create new contact
	 * @param lName
	 * @param dept
	 * @param email
	 * @param mobile
	 * @param mailCity
	 * @param mailState
	 * @param mailCountry
	 */
	public void createNewContact( String lName,String dept ,String mobile,String email,String mailCity,String mailState,String mailCountry)
	{
		getLastNameTextField().sendKeys(lName);
		getDepartmentTextField().sendKeys(dept);
		getEmailTextField().sendKeys(email);
		getMobileTextField().sendKeys(mobile);
		getMailingCityTextField().sendKeys(mailCity);
		getMailingStateTextField().sendKeys(mailState);
		getMailingCountyTextField().sendKeys(mailCountry);
		getSaveButton().click();
	}

}
