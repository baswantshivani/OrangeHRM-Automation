package testcases; 
import org.testng.Assert; 
import org.testng.annotations.AfterTest; 
import org.testng.annotations.BeforeTest; 
import org.testng.annotations.Test; 
import pages.DashboardPage; 
import pages.LoginPage; 
import utilities.BaseClass; 
import com.aventstack.extentreports.ExtentReports; 
import com.aventstack.extentreports.ExtentTest; 
import com.aventstack.extentreports.Status; 
import utilities.ExtentReportManager; 

public class LoginTest extends BaseClass 
{ 
	LoginPage loginPage; 
	DashboardPage dashboardPage; 
	ExtentReports extent; 
	ExtentTest test; 
	@BeforeTest 
	public void startReport() 
	{ 
		extent = ExtentReportManager.getReportObject(); 
		
	}
	@Test(priority=1) 
	public void validLoginTest() 
	{ 
		test = extent.createTest("Valid Login Test"); 
		loginPage = new LoginPage(driver); 
		loginPage.enterUsername("Admin"); 
		loginPage.enterPassword("admin123"); 
		loginPage.clickLogin(); 
		dashboardPage = new DashboardPage(driver); 
		Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard is not displayed after login!"); 
		test.log(Status.PASS, "Valid login test passed!"); 
		} 
	
	@Test(priority=2) 
	public void invalidLoginTest() 
	{ 
		test = extent.createTest("InValid Login Test"); 
		loginPage = new LoginPage(driver); 
		loginPage.enterUsername("wronguser"); 
		loginPage.enterPassword("wrongpass"); 
		loginPage.clickLogin(); 
		Assert.assertEquals(loginPage.getInvalidCredentialsError(), "Invalid credentials"); 
		test.log(Status.PASS, "Invalid login validated!"); 
		
	} 
	@Test(priority=3) 
	public void emptyFieldsTest() 
	{ 
		test = extent.createTest("Empty fields Test"); 
		loginPage = new LoginPage(driver); 
		// loginPage.enterUsername(""); 
		// loginPage.enterPassword(""); 
		loginPage.clickLogin(); Assert.assertEquals(loginPage.getValidationError(), "Required"); 
		test.log(Status.PASS, "Empty fields test"); 
		} 
	
	@AfterTest 
	public void endReport() 
	{ 
		extent.flush(); 
	} 
	

}