package com.tutorialsninja.qa.testcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.Base;
import com.tutorialsninja.qa.base.ConfigFileReader;
import com.tutorialsninja.qa.base.TestDataFileReader;
import com.tutorialsninja.qa.pages.AccountSuccessPage;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.RegisterPage;
import com.tutorialsninja.qa.utils.Utilities;

import junit.framework.Assert;

public class RegisterTest extends Base
{
	public RegisterTest()
	{
		super();
	}
	ConfigFileReader configFileReader = new ConfigFileReader();
	TestDataFileReader testDataFileReader = new TestDataFileReader();
	public WebDriver driver;
	RegisterPage register;
	AccountSuccessPage accountSuccessPage;
	@BeforeMethod
	public void setup()
	{
		driver = initializeBrowserandOpenApplicationURL(configFileReader.getProperty("browserName"));
		HomePage homePage = new HomePage(driver);
		homePage.clickOnMyAccount();
		register = homePage.selectRegisterOption();
	}
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	@Test(priority=1)
	public void verifyRegisteringAnAccountWithMandatoryFeilds()
	{
	    register.enterFirstName(testDataFileReader.getProperty("firstName"));
		register.enterLastName(testDataFileReader.getProperty("lastName"));
		register.enterEmail(Utilities.generateTimestampEmail());
		register.enterTelephone(testDataFileReader.getProperty("telephoneNumber"));
		register.enterPassword(configFileReader.getProperty("validPassword"));
		register.enterconfirmPassword(configFileReader.getProperty("validPassword"));
		register.selectPrivacyPolicy();
		accountSuccessPage=register.clickcontinueButton();
		String actaualSuccessHeading = accountSuccessPage.retreiveaccountSuccessPage();
		Assert.assertEquals(actaualSuccessHeading, testDataFileReader.getProperty("accountSuccessfullyCreatedHeading"));
	
	}
	@Test(priority=2)
	public void verifyRegisteringAnAccountByProvidingAllFeilds()
	{
	    register.enterFirstName(testDataFileReader.getProperty("firstName"));
		register.enterLastName(testDataFileReader.getProperty("lastName"));
		register.enterEmail(Utilities.generateTimestampEmail());
		register.enterTelephone(testDataFileReader.getProperty("telephoneNumber"));
		register.enterPassword(configFileReader.getProperty("validPassword"));
		register.enterconfirmPassword(configFileReader.getProperty("validPassword"));
		register.clickOnYesNewsLetter();
		register.selectPrivacyPolicy();
		accountSuccessPage=register.clickcontinueButton();
		String actaualSuccessHeading = accountSuccessPage.retreiveaccountSuccessPage();
		Assert.assertEquals(actaualSuccessHeading, testDataFileReader.getProperty("accountSuccessfullyCreatedHeading"));	
	}
	@Test(priority=3)
	public void verifyRegisteringAnAccountByProvidingExistingEmailAddress()
	{
		register.enterFirstName(testDataFileReader.getProperty("firstName"));
		register.enterLastName(testDataFileReader.getProperty("lastName"));
		register.enterEmail(configFileReader.getProperty("validEmail"));
		register.enterTelephone(testDataFileReader.getProperty("telephoneNumber"));
		register.enterPassword(configFileReader.getProperty("validPassword"));
		register.enterconfirmPassword(configFileReader.getProperty("validPassword"));
		register.selectPrivacyPolicy();
		accountSuccessPage =register.clickcontinueButton();
		String alreadymailexist = register.retreivealreadyEmailAddressExist();
		Assert.assertEquals(alreadymailexist, testDataFileReader.getProperty("emailAddressExist"));
	
	}
	@Test(priority=4)
	public void verifyRegisteringAccountByProvidingwithoutAnyFeilds()
	{
		register.clickcontinueButton();
		String WarningMessage = register.retreivePrivacyPolicyWarning();
		Assert.assertTrue(WarningMessage.contains(testDataFileReader.getProperty("privacypolicyWarning")));
	
		
	}

}
