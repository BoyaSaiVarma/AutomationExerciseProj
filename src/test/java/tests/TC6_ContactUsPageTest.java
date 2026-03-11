package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import Basic.Base;
import pages.ContactPage;
import pages.HomePage;
import org.testng.annotations.Test;

public class TC6_ContactUsPageTest {

	HomePage homePage;
	ContactPage contactPage;
	
	@BeforeMethod
	public void setUp() {
		Base.setup();
		homePage=new HomePage();
		contactPage=new ContactPage();
	}
	
	@Test
	public void contactUsPageTest() {
		//Assert.assertTrue(homePage.visibleHomePage());
		homePage.visibleHomePage("https://automationexercise.com/");
		homePage.clickContactUsBtn();
		Assert.assertTrue(contactPage.verifyGetInTouchText());
		contactPage.enterContactDetails();
		
		contactPage.clickContactSubmit();
		
		Assert.assertTrue(contactPage.verifyContactSubmissionMsg());
		contactPage.clickHomeBtn();
		homePage.visibleHomePage("https://automationexercise.com/");
		
	}
	
	
	@AfterMethod
	void tearDown() {
		Base.closeBrowser();
	}
	
}
