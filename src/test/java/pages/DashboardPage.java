package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage {

	WebDriver driver;
	WebDriverWait wait;
	
	//locators
	@FindBy(xpath="//h6[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']")
	WebElement dashboardTitle;

	//constructor
	public DashboardPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	    wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	//Actions 
	public String getDashboardTitle()
	{
		return dashboardTitle.getText(); //returns the text "Dashboard"
	}
	
	public boolean isDashboardDisplayed()
	{
	    wait.until(ExpectedConditions.visibilityOf(dashboardTitle));
		return dashboardTitle.isDisplayed();  //returns true if dashboard heading is visible
	}                                         //returns false if not visible
	
	
	
}

















































