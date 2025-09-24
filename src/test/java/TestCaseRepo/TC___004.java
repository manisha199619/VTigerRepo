package TestCaseRepo;

import org.testng.annotations.Test;

import genericutillity.BaseClass;
import objectRepo.ContactPge;
import objectRepo.CreatingNewContactPage;
import objectRepo.HomePage;

public class TC___004 extends BaseClass {
	@Test(groups= {"Sanity"})
	public void CON__001() throws Exception
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnContactsMenu();
		ContactPge cp=new ContactPge(driver);
		cp.clickOnCreatingContactIcon();
		String fName=eUtil.getDataFromExcelFile("Contacts", 1, 1);
		String lName=eUtil.getDataFromExcelFile("Contacts", 1, 2);
		
		CreatingNewContactPage cncp=new CreatingNewContactPage(driver);
		cncp.createNewContact(driver,fName, lName);
		
}
}
