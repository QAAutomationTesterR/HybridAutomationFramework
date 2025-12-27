package testClasses;

import org.testng.annotations.Test;

import PageObjects.LoginPage;
import PageObjects.MyAccountsPage;
import PageObjects.RegistrationPage;
import testBase.BaseClass;
import utilities.DataProviderForTests;

public class TC02_LoginAccount extends BaseClass {
	
	
	@Test(dataProvider = "AppTestData",dataProviderClass=DataProviderForTests.class,groups = {"Sanity","Regression"})
	public void loginTests(String email,String password)
	{
	
	logger.info("Execution is just begin");
	LoginPage LoginPage = new LoginPage(driver);
	
	MyAccountsPage AccPage = new MyAccountsPage(driver);
	
	AccPage.clickMyAccount();
	logger.info("Navigated to MyAccount");
	AccPage.clickLogin();
	logger.info("Navigated to Login");
	
	LoginPage.enterEmail(email);
	
	LoginPage.enterPassword(password);
	
	LoginPage.clickLogin();
	

}
}
