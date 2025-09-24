package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPge {
	@FindBy(xpath="//img[@title='Create Contact...']")
	private WebElement creatingNewContactIcon;
	public ContactPge(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public WebElement getCreatingNewContactIcon() {
		return creatingNewContactIcon;
	}
	/**
	 * This is buisness library to click on creating new contact icon
	 */
	
	public void clickOnCreatingContactIcon()
	{
		getCreatingNewContactIcon().click();
	}

}
