package testClasses;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.MyAccountsPage;
import PageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC01_RegisterAccount extends BaseClass {
	
	@Test(groups = {"Regression"})
	public void registerAccount()
	{
		
		logger.info("Execution is just begin");
		RegistrationPage RegPage = new RegistrationPage(driver);
		
		MyAccountsPage AccPage = new MyAccountsPage(driver);
		
		AccPage.clickMyAccount();
		logger.info("Navigated to MyAccount");
		AccPage.clickRegister();
		logger.info("Navigated to Register");
		BaseClass ba = new BaseClass();
		
		RegPage.enterFirstName(ba.randomAlphabetic(5));
		
		RegPage.enterLastName(ba.randomAlphabetic(5));
		
		RegPage.enterEmail(ba.randomAlphabetic(5)+"@gmail.com");
		
		RegPage.enterPhone(ba.randomNumeric(10));
		
		String Password = ba.randomNumeric(5);
		
		RegPage.enterPassword("Testing@12");
		
		RegPage.enterConfirmPassword("Testing@12");
		
		RegPage.clickAgree();
		
		RegPage.clickSubmit();
		logger.info("Navigated to Registration Confirmation");
		Assert.assertTrue(RegPage.isAccountCreated());
		
	}

}
