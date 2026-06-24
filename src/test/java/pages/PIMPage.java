package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PIMPage {

	WebDriver driver;
	WebDriverWait wait;
	
	public PIMPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	
	@FindBy(xpath="//span[text()='PIM']")
	WebElement pimMenu;

	@FindBy(xpath="//button[normalize-space()='Add']")
	WebElement addEmployeeButton;

	@FindBy(xpath="//input[@placeholder='First Name']")
	WebElement firstName;

	@FindBy(xpath="//input[@placeholder='Last Name']")
	WebElement lastName;

	@FindBy(xpath="//label[text()='Employee Id']/following::input[1]")
	WebElement employeeId;

	@FindBy(xpath="//button[@type='submit']")
	WebElement saveButton;
	
	@FindBy(xpath="//h6[@class='oxd-text oxd-text--h6 orangehrm-main-title']")
	WebElement personalDetailsHeader;


	public void clickPIMMenu()
	{
		wait.until(ExpectedConditions.elementToBeClickable(pimMenu));
		pimMenu.click();
	}

	public void clickAddEmployee()
	{
		wait.until(ExpectedConditions.elementToBeClickable(addEmployeeButton));
		addEmployeeButton.click();
	}

	public void enterFirstName(String fname)
	{
		firstName.sendKeys(fname);
	}

	public void enterLastName(String lname)
	{
		lastName.sendKeys(lname);
	}
	
	public void clearAndEnterEmployeeId(String empId) {
	    employeeId.clear();
	    employeeId.sendKeys(empId);
	}

	public void clickSave()
	{
	    wait.until(ExpectedConditions.elementToBeClickable(saveButton));

	    ((JavascriptExecutor)driver)
	        .executeScript("arguments[0].scrollIntoView(true);", saveButton);

	    saveButton.click();
	}

	public boolean isEmployeeAdded() {
	    wait.until(ExpectedConditions.visibilityOf(personalDetailsHeader));
	    return personalDetailsHeader.isDisplayed();
	}
}













































