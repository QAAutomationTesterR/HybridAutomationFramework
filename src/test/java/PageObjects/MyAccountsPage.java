package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountsPage extends BasePage {
	
	public WebDriver driver;
	
	//Constructor
	
	public MyAccountsPage(WebDriver driver)
	{
		
		super(driver);
	}
	//Locator
	@FindBy(xpath ="//span[text()='My Account']")
	WebElement MyAccount;
	
	@FindBy(xpath ="//a[normalize-space()='Register']")
	WebElement Register;
	
	@FindBy(xpath ="//a[normalize-space()='Login']")
	WebElement Login;
	
	//Action Methods
	
	public void clickMyAccount()
	{
		MyAccount.click();
	}

	public void clickRegister()
	{
		Register.click();
	}

	public void clickLogin()
	{
		Login.click();
	}

	
}
