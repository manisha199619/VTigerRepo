package TestCaseRepo;

import org.testng.annotations.Test;

import genericutillity.BaseClass;
import objectRepo.ContactPge;
import objectRepo.CreatingNewContactPage;
import objectRepo.HomePage;

public class TC___005 extends BaseClass {
	@Test(groups= {"Regression"})
	public void CON__002() throws Exception
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnContactsMenu();
		ContactPge cp=new ContactPge(driver);
		cp.clickOnCreatingContactIcon();
		String lName=eUtil.getDataFromExcelFile("Contacts", 4, 1);
		String title=eUtil.getDataFromExcelFile("Contacts", 4, 2);
		String department=eUtil.getDataFromExcelFile("Contacts", 4, 3);
		String email=eUtil.getDataFromExcelFile("Contacts", 4, 4);
		String mobile=eUtil.getDataFromExcelFile("Contacts", 4, 5);
		CreatingNewContactPage cncp=new CreatingNewContactPage(driver);
		cncp.createNewContact(lName, title, department, email, mobile);
	
}
}
