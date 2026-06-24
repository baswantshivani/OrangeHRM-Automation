package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.PIMPage;
import utilities.BaseClass;

public class PIMTest extends BaseClass {

	LoginPage loginPage;
	PIMPage pimPage;
	
    static String uniqueEmpId = "EMP" + System.currentTimeMillis();

	@Test
	public void addEmployeeTest()
	{
		loginPage = new LoginPage(driver);
		loginPage.enterUsername("Admin");
		loginPage.enterPassword("admin123");
		loginPage.clickLogin();
		
		
		pimPage = new PIMPage(driver);
		
		pimPage.clickPIMMenu();
		pimPage.clickAddEmployee();
		
		pimPage.enterFirstName("John");
		pimPage.enterLastName("Smith");
		
        pimPage.clearAndEnterEmployeeId(uniqueEmpId);

		pimPage.clickSave();
		
		Assert.assertTrue(pimPage.isEmployeeAdded());
		

	}
	
	
}


















































