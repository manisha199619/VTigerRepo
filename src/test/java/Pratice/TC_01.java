package Pratice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import genericutillity.BaseClass;
import genericutillity.ExcelUtility;
import genericutillity.PropertiesUtility;
import genericutillity.SeleniumUtility;
import objectRepo.CreatingNewLead;
import objectRepo.HomePage;
import objectRepo.LeadsPage;
import objectRepo.LoginPage;

public class TC_01 extends BaseClass {

    @Test
    public void LE_001() throws Exception {
        WebDriver driver=new ChromeDriver();
//        SeleniumUtility sUtil=new SeleniumUtility();
          ExcelUtility eUtil=new  ExcelUtility();
//        PropertiesUtility pUtil=new PropertiesUtility();
//        sUtil.maximizeWindow(driver);
//        sUtil.impilicityWait(driver, 20);
//        String URL=pUtil.getDataFromPropertiesFile("url");
//        sUtil.getaplication(driver, URL);
//       
//        String UN = pUtil.getDataFromPropertiesFile("username");
//        String PWD = pUtil.getDataFromPropertiesFile("password");
//        LoginPage lop = new LoginPage(driver);
//        lop.loginToApplication(UN, PWD);
        HomePage hp=new HomePage(driver);
        hp.clickOnLeadsMenu();
        LeadsPage lp=new LeadsPage(driver);
        lp.clickOnCreateNewLeadIcon();
        String fName=eUtil.getDataFromExcelFile("Lead",1,1);
        String lName=eUtil.getDataFromExcelFile("Lead",1,2);
        String comapny=eUtil.getDataFromExcelFile("Lead",1,3);
        CreatingNewLead cnlp=new CreatingNewLead(driver);
        cnlp.createNewLead(fName, lName, comapny);
//        hp.signOutOperation(driver);
//        driver.quit();
        
    }
}

