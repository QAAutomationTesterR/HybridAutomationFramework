package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {

	public RegistrationPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath ="//input[@id='input-firstname']")
	WebElement txt_FirstName;
	
	@FindBy(xpath ="//input[@id='input-lastname']")
	WebElement txt_LastName;
	
	@FindBy(xpath ="//input[@id='input-email']")
	WebElement txt_email;
	
	@FindBy(xpath ="//input[@id='input-telephone']")
	WebElement txt_telephone;
	
	@FindBy(xpath ="//input[@id='input-password']")
	WebElement txt_Password;
	
	@FindBy(xpath ="//input[@id='input-confirm']")
	WebElement txt_confirmPassword;
	
	@FindBy(xpath ="//input[@name='agree']")
	WebElement chkbox_Agree;
	
	@FindBy(xpath ="//input[@value='Continue']")
	WebElement btn_Continue;
	
	@FindBy(xpath ="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement lbl_isAccountCreated;
	

	
	public void enterFirstName(String firstname)
	{
		txt_FirstName.sendKeys(firstname);
	}

	public void enterLastName(String lastname)
	{
		txt_LastName.sendKeys(lastname);
	}

	public void enterEmail(String email)
	{
		
		txt_email.sendKeys(email);
	}

	public void enterPhone(String Phone)
	{
		txt_telephone.sendKeys(Phone);
	}

	public void enterPassword(String Password)
	{
		txt_Password.sendKeys(Password);
	}

	public void enterConfirmPassword(String CPassword)
	{
		
		txt_confirmPassword.sendKeys(CPassword);
	}

	public void clickAgree()
	{
		
		chkbox_Agree.click();
	}

	public void clickSubmit()
	{
		
		btn_Continue.click();
	}
	
	public boolean isAccountCreated()
	
	{
		try
		{
			boolean result = lbl_isAccountCreated.isDisplayed();
			
			return result;
		}
		catch (Exception e) {
			
			return false;
		}
		
	}

}
