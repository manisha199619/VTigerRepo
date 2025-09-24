package TestCaseRepo;

import org.testng.annotations.Test;

import genericutillity.BaseClass;
import objectRepo.CreatingNewLead;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

public class TC___002 extends BaseClass {
	@Test(groups= {"Sanity"})
	public void LE_002() throws Exception
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lp=new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		
		String lName=eUtil.getDataFromExcelFile("Lead", 4, 1);
		String company=eUtil.getDataFromExcelFile("Lead", 4, 2);
		String leadSource=eUtil.getDataFromExcelFile("Lead", 4, 3);
		String emp=eUtil.getDataFromExcelFile("Lead", 4, 4);
		String mobile=eUtil.getDataFromExcelFile("Lead", 4, 5);
		CreatingNewLead cnlp=new CreatingNewLead(driver);
		cnlp.createNewLead(lName, company, leadSource, emp, mobile);
	}
	

}
