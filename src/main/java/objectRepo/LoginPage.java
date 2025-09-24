package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
//	Declaration of webPage
	@FindBy(xpath = "//input[@type='text']")
	private WebElement usernameTextField;
	
	@FindBy(xpath = "//input[@type='password']")
	private WebElement passwordTextField;
	
	@FindBy(xpath = "//input[@type='submit']")
	private WebElement loginButton;
	
//	Intialization of webelement
	
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
//	public getter
	
	public WebElement getUsernameTextField() {
		return usernameTextField;
	}
	public WebElement getPasswordTextField() {
		return passwordTextField;
	}
	public WebElement getLoginButton() {
		return loginButton;
	}
	
//	Utilization of WebElement
	/**
	 * This is a buisness library /user defined method to perform login operation to the webapllication
	 * @param UN
	 * @param PWD
	 */
	public void loginToApplication(String UN  , String  PWD)
	{
		getUsernameTextField().sendKeys(UN);
		getPasswordTextField().sendKeys(PWD);
		getLoginButton().click();
		
	}

}
