package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	WebDriver driver;
	WebDriverWait wait;
	
	//locators
	@FindBy(name="username")
	WebElement username;
	
	@FindBy(name="password")
	WebElement password;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement loginButton;
	
	@FindBy(xpath = "(//span[contains(@class,'oxd-input-field-error-message')])[1]")
    List<WebElement> validationError;
	
    @FindBy(xpath = "//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")
    WebElement invalidCredentialsError;
	
	//constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }
	
	//Actions
    public void enterUsername(String uname)
    {
        wait.until(ExpectedConditions.visibilityOf(username));
    	username.clear();        
        username.sendKeys(uname);
    }
    
    public void enterPassword(String pwd) {
        wait.until(ExpectedConditions.visibilityOf(password));
        password.clear();
        password.sendKeys(pwd);
    }
    
    public void clickLogin() {
      
    	wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }
    
    public String getValidationError() 
    {
        wait.until(ExpectedConditions.visibilityOfAllElements(validationError));
        return validationError.get(0).getText();
    }
    
    public String getInvalidCredentialsError() 
    {
    	wait.until(ExpectedConditions.visibilityOf(invalidCredentialsError));
        return invalidCredentialsError.getText();
    }
	
}






