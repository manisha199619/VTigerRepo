package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OragnisationsPage {
	@FindBy(xpath="//a[@class='listFormHeaderLinks']/../../following-sibling::tr/td/a")
	private WebElement Organization;
	
	public OragnisationsPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getOrganization() {
		return Organization;
	}

	public void clickOnOragnizations()
	{
		getOrganization().click();
	}

}
