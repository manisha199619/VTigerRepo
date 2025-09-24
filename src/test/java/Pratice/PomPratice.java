package Pratice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericutillity.PropertiesUtility;
import genericutillity.SeleniumUtility;
import objectRepo.LoginPage;

public class PomPratice {

	public static void main(String[] args) throws Exception {
		PropertiesUtility pUtil=new PropertiesUtility();
		SeleniumUtility sUtil=new SeleniumUtility();
		WebDriver driver=new ChromeDriver();
		sUtil.maximizeWindow(driver);
		sUtil.impilicityWait(driver, 15);
		String URL=pUtil.getDataFromPropertiesFile("url");
		String UN=pUtil.getDataFromPropertiesFile("username");
		String PWD=pUtil.getDataFromPropertiesFile("password");
		sUtil.getaplication(driver, URL);
		
		LoginPage lp=new LoginPage(driver);
		lp.loginToApplication(UN, PWD);

	}

}
