package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericutillity.SeleniumUtility;

public class HomePage {
	@FindBy(xpath="//a[@href='index.php?module=Leads&action=index']")
	private WebElement leadsMenu;
	@FindBy(xpath="//a[text()='Contacts']")
	private WebElement contactsMenu;
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement accountsIcon;
	@FindBy(xpath="//a[text()='Sign Out']")
	private WebElement signOutOption;
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements( driver , this);
	}
	/**
	 * this is gettermethod
	 * @return
	 */

	public WebElement getLeadsMenu() {
		return leadsMenu;
	}

	public WebElement getContactsMenu() {
		return contactsMenu;
	}

	public WebElement getAccountsIcon() {
		return accountsIcon;
	}

	public WebElement getSignOutOption() {
		return signOutOption;
	}
	/**
	 * This is a buisness library to click on leadsmenu
	 */
	
	public void clickOnLeadsMenu()
	{
		getLeadsMenu().click();
		
	}
	/**
	 * This is a buisness library to click on contactsmenu
	 */
	public void clickOnContactsMenu()
	{
		getContactsMenu().click();
	}
	/**
	 * This is buisness library to perform signout operation
	 * @param driver
	 */
	public void signOutOperation(WebDriver driver)
	{
		SeleniumUtility sUtil=new SeleniumUtility();
				sUtil.mouseHoveringAction(driver,getAccountsIcon());
				getSignOutOption().click();
	}

}
