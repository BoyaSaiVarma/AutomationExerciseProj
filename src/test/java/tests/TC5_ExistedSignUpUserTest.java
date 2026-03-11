package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Basic.Base;
import pages.HomePage;
import pages.SignUpPage;

public class TC5_ExistedSignUpUserTest {
	
	HomePage homepage;
	SignUpPage signuppage;
	
	@BeforeMethod
	public void setUp() {
		Base.setup();
		homepage = new HomePage();
		signuppage = new SignUpPage();
		
	}
	
	@Test
	public void existedSignUpUserTest() {
		//Assert.assertTrue(homepage.visibleHomePage());
		homepage.visibleHomePage("https://automationexercise.com/");
		
		homepage.signUpButton();
		
		Assert.assertTrue(signuppage.signUpVerify());
		signuppage.signupExistedDetails();
		
		Assert.assertTrue(signuppage.existedErrorMsg());
		

	}
	
	@AfterMethod
	public void teardown() {
		Base.closeBrowser();
	}

	
}
