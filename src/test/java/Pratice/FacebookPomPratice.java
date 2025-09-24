package Pratice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericutillity.SeleniumUtility;

public class FacebookPomPratice {
	@FindBy(xpath="//input[@type='text']")
	WebElement email;
	@FindBy(xpath="//input[@type='password']")
	WebElement password;
	public FacebookPomPratice(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	
	public static void main(String[] args) throws InterruptedException {
	SeleniumUtility sUtil=new SeleniumUtility();
	WebDriver driver=new ChromeDriver();
	sUtil.maximizeWindow(driver);
	sUtil.impilicityWait(driver, 15);
	sUtil.getaplication(driver, "https://www.facebook.com/");
	FacebookPomPratice f=new FacebookPomPratice(driver);
	f.email.sendKeys("robin");
	Thread.sleep(1500);
	driver.navigate().refresh();
	f.email.sendKeys("manisha");
	
	}

}
