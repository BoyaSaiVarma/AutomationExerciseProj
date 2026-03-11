package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Basic.Base;
import pages.AccDeletedPage;
import pages.AccountCreatPage;
import pages.AccountInfoPage;
import pages.HomePage;
import pages.SignUpPage;

public class TC1_SignUpTest{
	HomePage homePage;
	SignUpPage signUpPage;
	
	AccountInfoPage accInfoPage;
	AccountCreatPage accCreatedPage;
	AccDeletedPage accDeletedPage;
	
	@BeforeMethod
	public void setUp() {
		
		Base.setup();
		homePage=new HomePage();
		signUpPage=new SignUpPage();
		accInfoPage=new AccountInfoPage();
		accCreatedPage=new AccountCreatPage();
		accDeletedPage=new AccDeletedPage();
		
		
	}
	
	
	@Test
	public void signUpTest() {
		
		//Assert.assertTrue();
		homePage.visibleHomePage("https://automationexercise.com/");
		
		homePage.signUpButton();
		
		
		Assert.assertTrue(signUpPage.signUpVerify(), "New User Sign Up is NOT visible");
		
		signUpPage.signUpDetails();
		
		
		Assert.assertTrue(accInfoPage.accInfoVerify(), "Enter Account Information Text  is NOT visible");
		
		accInfoPage.enterInfo();
		
	Assert.assertTrue(accCreatedPage.verifyAccCreated(), "Account Created is NOT visbile");
	
		accCreatedPage.clickContinueBtn();
		
		
		Assert.assertTrue(accDeletedPage.verifyuserName(), "login user with name is NOT visible");
		
		accDeletedPage.clickDelBtn();
		Assert.assertTrue(accDeletedPage.verifyUserDel(), "Account Deleted TEXT is NOT visbile");
		
		accDeletedPage.clickContinueBtn();
//		
		
	}
	
	
	@AfterMethod
	public void tearDown() {
	Base.closeBrowser();
	}


}
