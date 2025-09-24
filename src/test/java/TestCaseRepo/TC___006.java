package TestCaseRepo;

import org.testng.annotations.Test;

import genericutillity.BaseClass;
import objectRepo.ContactPge;
import objectRepo.CreatingNewContactPage;
import objectRepo.HomePage;

public class TC___006 extends BaseClass {
	@Test(groups= {"Regression"})
	public void CON__002() throws Exception
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnContactsMenu();
		ContactPge cp=new ContactPge(driver);
		cp.clickOnCreatingContactIcon();
		String lName=eUtil.getDataFromExcelFile("Contacts", 7, 1);
		String department=eUtil.getDataFromExcelFile("Contacts", 7, 2);
		String mobile=eUtil.getDataFromExcelFile("Contacts", 7, 3);
		String email=eUtil.getDataFromExcelFile("Contacts", 7, 4);
		String mailCity=eUtil.getDataFromExcelFile("Contacts", 7, 5);
		String mailState=eUtil.getDataFromExcelFile("Contacts", 7, 6);
		String mailCountry=eUtil.getDataFromExcelFile("Contacts", 7, 7);
		CreatingNewContactPage cncp=new CreatingNewContactPage(driver);
		cncp.createNewContact(lName, department,  mobile, email, mailCity, mailState,mailCountry);
	
}
}
