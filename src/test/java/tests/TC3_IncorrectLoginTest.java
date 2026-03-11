package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Basic.Base;
import pages.AccDeletedPage;
import pages.HomePage;
import pages.LoginPage;
import pages.SignUpPage;

   public class TC3_IncorrectLoginTest {
	HomePage homePage;
	SignUpPage signUpPage;
	AccDeletedPage accDeletedPage;
	LoginPage loginPage;
	
	
	@BeforeMethod
	public void setUp() {
		Base.setup();
		homePage=new HomePage();
		signUpPage=new SignUpPage();
		loginPage = new LoginPage();
		
		
	}
	@Test
	private void incorrectLoginDetails() {
		//Assert.assertTrue(homePage.visibleHomePage());
		homePage.visibleHomePage("https://automationexercise.com/");
		
		homePage.signUpButton();
		
		Assert.assertTrue(loginPage.visibleLogin());
		loginPage.enterIncorrectLoginDetails();
		loginPage.clickLoginBtn();
		Assert.assertTrue(loginPage.incorrectLogin());
		

	}
	
	@AfterMethod
	void tearDown() {
		Base.closeBrowser();
	}
	
	
	
	
	
	

}
