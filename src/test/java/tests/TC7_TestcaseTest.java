package tests;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Basic.Base;
import pages.HomePage;
import pages.TestCasePage;


public class TC7_TestcaseTest {
	
	HomePage homePage;
	TestCasePage testPage;
	
	
	@BeforeMethod
	public void setUp() {
		Base.setup();
		homePage=new HomePage();
		testPage = new TestCasePage();
	}
	
	@Test
	public void testcasePageTest() {
		//Assert.assertTrue(homePage.visibleHomePage());
		homePage.visibleHomePage("https://automationexercise.com/");
		
		testPage.clickTestCaseBtn();
		Assert.assertTrue(testPage.visibleTests());
		

	}
	
	@AfterClass
	public void tearDown()  {
		Base.closeBrowser();
		
	}
	
	
		
}
