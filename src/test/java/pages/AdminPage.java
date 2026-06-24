package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdminPage {

	WebDriver driver;
	WebDriverWait wait;
	
	//constructor
	public AdminPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	//locators
	@FindBy(xpath="//span[text()='Admin']")
	WebElement adminMenu;
	
	@FindBy(xpath="//h6[text()='Admin']")
	WebElement adminHeader;
	
	@FindBy(xpath = "//button[normalize-space()='Add']")
	WebElement addButton;
	
	@FindBy(xpath = "//label[text()='User Role']/following::div[contains(@class,'oxd-select-text--active')][1]")
	WebElement userRoleDropdown;
	
	@FindBy(xpath = "//div[@role='option']//span[text()='Admin']")
	WebElement adminRoleOption;
	
	@FindBy(xpath = "//label[text()='Status']/following::div[contains(@class,'oxd-select-text')][1]")
	WebElement statusDropdown;
	
	@FindBy(xpath = "//div[@role='option']//span[text()='Enabled']")
	WebElement enabledOption;
	
	@FindBy(xpath = "//label[text()='Username']/following::input[1]")
	WebElement username;
	
	@FindBy(xpath = "(//input[@type='password'])[1]")
	WebElement password;
	
	@FindBy(xpath = "(//input[@type='password'])[2]")
	WebElement confirmPassword;
	
	@FindBy(xpath = "//button[@type='submit']")
	WebElement saveButton;
	
	@FindBy(xpath= "//input[@placeholder='Type for hints...']")
	WebElement employeeName;
	
	@FindBy(xpath="//div[@role='option']")
	WebElement employeeSuggestion;
	
	@FindBy(xpath = "//label[text()='Username']/following::input[1]")
	WebElement searchUsername;

	@FindBy(xpath = "//button[normalize-space()='Search']")
	WebElement searchButton;

	@FindBy(xpath = "//div[@class='oxd-table-body']")
	WebElement searchResult;
	
//	@FindBy(xpath="//div[@class='oxd-table-cell-actions']/button[1]")
//	WebElement deleteButton;
	
	@FindBy(xpath="//i[contains(@class,'bi-trash')]")
	WebElement deleteButton;
	
	@FindBy(xpath="//button[normalize-space()='Yes, Delete']")
	WebElement confirmDeleteButton;
	
	@FindBy(xpath="//div[@class='oxd-table-cell-actions']/button[2]")
	WebElement editButton;
	
	@FindBy(xpath="//label[text()='Status']/following::div[contains(@class,'oxd-select-text')][1]")
	WebElement editStatusDropdown;
	
	@FindBy(xpath="//div[@role='option']//span[text()='Disabled']")
	WebElement disabledOption;
	
	//Actions
	public void clickAdminMenu()
	{
		wait.until(ExpectedConditions.elementToBeClickable(adminMenu));
		adminMenu.click();
	}
	
	public boolean isAdminPageDisplayed()
	{
		wait.until(ExpectedConditions.visibilityOf(adminHeader));
		return adminHeader.isDisplayed();
	}
	
	public void clickAddButton()
	{
		wait.until(ExpectedConditions.elementToBeClickable(addButton));
		addButton.click();
	}
	
	public void selectUserRole()
	{
		 wait.until(ExpectedConditions.visibilityOf(userRoleDropdown));
		
		wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdown));
		userRoleDropdown.click();
		
		wait.until(ExpectedConditions.elementToBeClickable(adminRoleOption));
		adminRoleOption.click();
	}
	
	public void selectStatus()
	{
		statusDropdown.click();
		wait.until(ExpectedConditions.elementToBeClickable(enabledOption));
		enabledOption.click();
	}
	
	public void enterEmployeeName(String empName)
	{
		wait.until(ExpectedConditions.visibilityOf(employeeName));
		employeeName.sendKeys(empName);
		
		wait.until(ExpectedConditions.elementToBeClickable(employeeSuggestion));
		employeeSuggestion.click();
	}
	
	public void enterUsername(String user)
	{
		username.sendKeys(user);
	}
	
	public void enterPassword(String pwd)
	{
		password.sendKeys(pwd);
		confirmPassword.sendKeys(pwd);
	}
	
	public void clickSave()
	{
		wait.until(ExpectedConditions.elementToBeClickable(saveButton));
		saveButton.click();

	}
	
	public void addUser(String empName, String user, String pwd)
	{
		clickAddButton();
		selectUserRole();
		selectStatus();
		
		enterEmployeeName(empName);
		enterUsername(user);
		enterPassword(pwd);
		
		clickSave();
	}
		
	public void searchUser(String user)
	{
		searchUsername.clear();
		searchUsername.sendKeys(user);
		
		searchButton.click();
	    wait.until(ExpectedConditions.visibilityOf(searchResult));

	}
	
	public String getSearchResultUsername()
	{
		wait.until(ExpectedConditions.visibilityOf(searchResult));
		return searchResult.getText();
	}
	
	public void clickDeleteUser()
	{
		wait.until(ExpectedConditions.visibilityOf(deleteButton));
		deleteButton.click();
	}
	
	public void confirmDelete() {
	    wait.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("//button[normalize-space()='Yes, Delete']")));
	    driver.findElement(
	        By.xpath("//button[normalize-space()='Yes, Delete']")).click();
	}
	
	public void clickEditButton()
	{
	    WebElement editBtn = driver.findElement(org.openqa.selenium.By.xpath("//i[contains(@class,'bi-pencil-fill')]/parent::button"));

	    wait.until(ExpectedConditions.elementToBeClickable(editBtn));
	    editBtn.click();
	}
	
	public void changeStatusToDisabled()
	{
	    wait.until(ExpectedConditions.elementToBeClickable(editStatusDropdown));
	    editStatusDropdown.click();

	    wait.until(ExpectedConditions.elementToBeClickable(disabledOption));
	    disabledOption.click();
	}
	
	
}






































