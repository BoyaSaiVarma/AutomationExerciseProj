package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Basic.Base;
import pages.HomePage;
import pages.ProductsPage;

public class TC8_VerifyProductDetailsTest {

	HomePage homePage;
	ProductsPage productPage;
	
	
	
	@BeforeMethod
	public void setup() {
		Base.setup();
		homePage=new HomePage();
		productPage = new ProductsPage();
	}
	
	@Test
	public void verifyProductDetailsTest() {
		//Assert.assertTrue(homePage.visibleHomePage());
		homePage.visibleHomePage("https://automationexercise.com/");
	
		productPage.productBtn();
		Assert.assertTrue(productPage.VerifyProductPage());
		
		Assert.assertTrue(productPage.allProductsVisible(),"All products are not visible");
	
		productPage.firstViewProductBtmClick();
		
		boolean[] verifyFirstProductDetails = productPage.verifyFirstProductDetails();
		Assert.assertTrue(verifyFirstProductDetails[0]);
		Assert.assertTrue(verifyFirstProductDetails[1]);
		Assert.assertTrue(verifyFirstProductDetails[2]);
		Assert.assertTrue(verifyFirstProductDetails[3]);
		Assert.assertTrue(verifyFirstProductDetails[4]);
		Assert.assertTrue(verifyFirstProductDetails[5]);
		
	}
	
	@AfterMethod
	public void teardown() {
		Base.closeBrowser();
	}
	
	
}
