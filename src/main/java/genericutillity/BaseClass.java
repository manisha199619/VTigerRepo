package genericutillity;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import objectRepo.HomePage;
import objectRepo.LoginPage;

public class BaseClass {
public SeleniumUtility sUtil=new SeleniumUtility();
public PropertiesUtility pUtil=new PropertiesUtility();
public ExcelUtility eUtil=new ExcelUtility();
public WebDriver  driver;
public static WebDriver sDriver;

@BeforeSuite(alwaysRun=true)
public void dbConnection() {
	System.out.println("DB CONNECTION CREATED");
	
}
@Parameters("browser")
@BeforeClass(alwaysRun=true)
public void launchBrowser(@Optional("chrome") String BROWSER) throws Exception

{
	if(BROWSER.equals("chrome"))
		driver=new ChromeDriver();
	else if(BROWSER.equals("edge"))
	driver=new EdgeDriver();
	else if(BROWSER.equals("firefox"))
	driver=new FirefoxDriver();
	else
		driver=new ChromeDriver();
	sDriver=driver;
	
	sUtil.maximizeWindow(driver);
	sUtil.impilicityWait(driver, 20);
	String URL=pUtil.getDataFromPropertiesFile("url");
	sUtil.getaplication(driver, URL);
	System.out.println("BROWSER LAUNCHED SUCCESSFUL");
	
}
@BeforeMethod(alwaysRun=true)
public void loginOperation() throws IOException
{
	LoginPage lop=new LoginPage(driver);
	String UN=pUtil.getDataFromPropertiesFile("username");
	String PWD=pUtil.getDataFromPropertiesFile("password");
	lop.loginToApplication(UN, PWD);
	System.out.println("LOGIN DONE SUCCESSFUL");
}
@AfterMethod(alwaysRun=true)
public void logoutOperation()
{
	HomePage hp=new HomePage(driver);
	hp.signOutOperation(driver);
	System.out.println("LOGOUT DONE SUCCESSFUL");
	
}
@AfterClass(alwaysRun=true)
public void CloseBrowser()
{
	driver.quit();
	System.out.println("BROWSER CLOSED SUCCESSFUL");
}
@AfterSuite(alwaysRun=true)
public void CloseDBConnection()
{
	System.out.println("DB CONNECTION CLOSED");
}

}
