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

public class TC2_LoginCorrectTest {

	HomePage homePage;
	SignUpPage signUpPage;
	AccDeletedPage accDeletedPage;
	LoginPage loginPage;

	@BeforeMethod
	public void setUp() {
		Base.setup();
		homePage = new HomePage();
		signUpPage = new SignUpPage();
		accDeletedPage = new AccDeletedPage();
		loginPage = new LoginPage();

	}

	@Test
	private void LoginUserTest() {

		//Assert.assertTrue(homePage.visibleHomePage());
		homePage.visibleHomePage("https://automationexercise.com/");

		homePage.signUpButton();

		Assert.assertTrue(loginPage.visibleLogin());

		loginPage.enterLoginDetails();
		loginPage.clickLoginBtn();
	

		Assert.assertTrue(accDeletedPage.verifyuserName());

//		accDeletedPage.clickDelBtn();
//		Assert.assertTrue(accDeletedPage.verifyUserDel());
//
//		accDeletedPage.clickContinueBtn();

	}

	@AfterMethod
	void tearDown() {
		Base.closeBrowser();
	}

}
