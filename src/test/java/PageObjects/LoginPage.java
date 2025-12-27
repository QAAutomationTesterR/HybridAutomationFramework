package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	
public WebDriver driver;
	
	//Constructor
	
	public LoginPage(WebDriver driver)
	{
		
		super(driver);
	}
	//Locator
	@FindBy(xpath ="//input[@id='input-email']")
	WebElement Email;
	
	@FindBy(xpath ="(//input[@id='input-password'])[1]")
	WebElement Password;
	
	@FindBy(xpath ="//input[@value='Login']")
	WebElement Login;
	
	//Action Methods
	
	public void enterEmail(String email)
	{
		Email.sendKeys(email);
	}

	public void enterPassword(String password)
	{
		Password.sendKeys(password);
	}

	public void clickLogin()
	{
		
		Login.click();
	}

	

}
