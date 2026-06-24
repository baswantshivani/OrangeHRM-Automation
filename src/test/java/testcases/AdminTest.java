package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.AdminPage;
import pages.DashboardPage;
import pages.LoginPage;
import utilities.BaseClass;

public class AdminTest extends BaseClass {

	LoginPage loginPage;
	DashboardPage dashboardPage;
	AdminPage adminPage;
	
	@Test(priority=1)
	public void verifyAdminModule() //Login->Go to admin page->verify admin page opens: this is the purpose of verifyAdminModule()
	{
		loginPage = new LoginPage(driver);
		loginPage.enterUsername("Admin");
		loginPage.enterPassword("admin123");
		loginPage.clickLogin();
		
		//Dashboard
		dashboardPage = new DashboardPage(driver);
		Assert.assertTrue(dashboardPage.isDashboardDisplayed(),"Dashboard not displayed");
		
		//Admin
		adminPage = new AdminPage(driver);
		adminPage.clickAdminMenu();
		Assert.assertTrue(adminPage.isAdminPageDisplayed(),"Admin page not displayed");
		
	}

	@Test(priority=2)
	public void addUserTest() //Login->Go to admin page->click add user->fill form->save user
	{
		loginPage = new LoginPage(driver);
		loginPage.enterUsername("Admin");
		loginPage.enterPassword("admin123");
		loginPage.clickLogin();
		
		adminPage = new AdminPage(driver);
		
		adminPage.clickAdminMenu();
		adminPage.clickAddButton();
		
		adminPage.selectUserRole();
		adminPage.selectStatus();
		
		adminPage.enterEmployeeName("Peter Mac Anderson");
		adminPage.enterUsername("testuser123");
		adminPage.enterPassword("testuser123");
		
		adminPage.clickSave();
		
	}
	
	@Test(priority = 3)
	public void searchUserTest()
	{
	    loginPage = new LoginPage(driver);
	    loginPage.enterUsername("Admin");
	    loginPage.enterPassword("admin123");
	    loginPage.clickLogin();

	    adminPage = new AdminPage(driver);
	    adminPage.clickAdminMenu();

	    adminPage.searchUser("Admin");

	    Assert.assertTrue(adminPage.getSearchResultUsername().contains("Admin"), "User not found in search results");
	    
	}
	
	@Test(priority=4, enabled=false)
	public void editUserStatusTest()
	{
	    loginPage = new LoginPage(driver);
	    loginPage.enterUsername("Admin");
	    loginPage.enterPassword("admin123");
	    loginPage.clickLogin();

	    adminPage = new AdminPage(driver);
	    
	    adminPage.clickAdminMenu();

	    adminPage.searchUser("testuser123");

	    adminPage.clickEditButton();

	    adminPage.changeStatusToDisabled();

	    adminPage.clickSave();

	}
	
	@Test(priority=5, enabled=false)
	public void deleteUserTest()
	{
		loginPage = new LoginPage(driver);
		loginPage.enterUsername("Admin");
		loginPage.enterPassword("admin123");
		loginPage.clickLogin();
		
		adminPage =new AdminPage(driver);
		adminPage.clickAdminMenu();
		
		adminPage.searchUser("testuser123");
		System.out.println(adminPage.getSearchResultUsername());
		adminPage.clickDeleteUser();
		adminPage.confirmDelete();
		
		
	}
	
}







































