package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Basic.Base;
import pages.AccDeletedPage;
import pages.HomePage;
import pages.LoginPage;

public class TC4_LogoutTest {
	
	HomePage homepage;
	LoginPage loginpage;
	AccDeletedPage delpage;
	
	
	
	@BeforeMethod
	public void setup() {
		Base.setup();
		homepage= new HomePage();
		loginpage = new LoginPage();
		delpage = new AccDeletedPage();
		
			// TODO Auto-generated method stub

	}
	
	
	@Test
	public void logoutUserTest() {
		//Assert.assertTrue(homepage.visibleHomePage());
		homepage.visibleHomePage("https://automationexercise.com/");
		
		homepage.signUpButton();
		
		Assert.assertTrue(loginpage.visibleLogin());
		
		loginpage.enterLoginDetails();
		loginpage.clickLoginBtn();
		
		Assert.assertTrue(delpage.verifyuserName());
		
		delpage.clickLogoutBtn();
		
		Assert.assertTrue(loginpage.visibleLogin());
		
		

	}
	@AfterMethod
	public void teardown() {
		Base.closeBrowser();
	}
	
	
	

}
