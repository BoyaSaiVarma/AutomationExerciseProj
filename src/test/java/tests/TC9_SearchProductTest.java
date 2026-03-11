package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Basic.Base;

import pages.HomePage;
import pages.ProductsPage;


public class TC9_SearchProductTest {
	
			HomePage homePage;
			ProductsPage productPage;
			
			
			
			@BeforeMethod
			public void setUp() {
				Base.setup();
				homePage=new HomePage();
				productPage = new ProductsPage();
			
			}
			@Test
			public void searchProductTest() {
				//Assert.assertTrue(homePage.visibleHomePage());
				homePage.visibleHomePage("https://automationexercise.com/");
				
				
				productPage.productBtn();
				Assert.assertTrue(productPage.VerifyProductPage());
				
				productPage.enterProduct();
				Assert.assertTrue(productPage.allProductsVisible());
				
				Assert.assertTrue(productPage.searchedProductText());
				
				Assert.assertTrue(productPage.searchRelatedProduct());
				
				
				
				
				
				
				
			}
			
			@AfterMethod
			void tearDown() {
				Base.closeBrowser();
			}

}
