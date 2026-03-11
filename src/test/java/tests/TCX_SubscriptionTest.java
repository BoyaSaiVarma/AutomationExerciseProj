package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Basic.Base;
import pages.HomePage;

public class TCX_SubscriptionTest {
	
	HomePage homePage;
	
	
	@BeforeMethod
	public void setUp() {
		Base.setup();
		homePage=new HomePage();
	}
	
	
	@Test
	public void subscriptionTest() {
		
		//Assert.assertTrue(homePage.visibleHomePage());
		homePage.visibleHomePage("https://automationexercise.com/");
		
		Assert.assertTrue(homePage.verifySubscription());
		
		homePage.emailforSubscription();
		Assert.assertTrue(homePage.verifySubsMessage());
	}
	
	
	@AfterMethod
	void tearDown() {
		Base.closeBrowser();
	}
}


