package TestCaseRepo;

import org.testng.annotations.Test;

import genericutillity.BaseClass;
import objectRepo.CreatingNewLead;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

public class TC___003 extends BaseClass {
	@Test(groups= {"Smoke","Regression"})
	public void LE_003() throws Exception
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lp=new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		
		String lName=eUtil.getDataFromExcelFile("Lead", 7, 1);
		String company=eUtil.getDataFromExcelFile("Lead", 7, 2);
		String title=eUtil.getDataFromExcelFile("Lead", 7, 3);
		String email=eUtil.getDataFromExcelFile("Lead", 7, 4);
		String country=eUtil.getDataFromExcelFile("Lead", 7, 5);
		String city=eUtil.getDataFromExcelFile("Lead", 7, 6);
		String state=eUtil.getDataFromExcelFile("Lead", 7, 7);
		CreatingNewLead cnlp=new CreatingNewLead(driver);
		cnlp.createNewLead(lName, company, title, email, country, city, state);
	}

}
