package TestCaseRepo;

import org.apache.commons.collections4.bag.SynchronizedSortedBag;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericutillity.BaseClass;
import objectRepo.CreatingNewLead;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

@Listeners(genericutillity.ListenersImplimentation.class)
public class TestTC___001 extends BaseClass {
	@Test(groups= {"Smoke","Sanity"})
	public void LE_001() throws Exception
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lp=new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		//		Assert.fail();
		String fName=eUtil.getDataFromExcelFile("Lead", 1, 1);
		String lName=eUtil.getDataFromExcelFile("Lead", 1, 2);

		String company=eUtil.getDataFromExcelFile("Lead", 1, 3);
		CreatingNewLead cnlp=new CreatingNewLead(driver);
		cnlp.createNewLead(fName, lName, company);
	}


	@Test
	public void demo()
	{
		System.out.println("Demo excuted");
		String un=System.getProperty("username");
		System.out.println(un);
		String pwd=System.getProperty("password");
		System.out.println(pwd);
	}

}
