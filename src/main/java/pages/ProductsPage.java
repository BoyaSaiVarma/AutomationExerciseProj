package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Basic.Base;

public class ProductsPage extends Base {

	public void productBtn() {

		closeAd(driver);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a[href='/products']"))).click();
		
	}

	public boolean VerifyProductPage() {
		try {
			closeAd(driver);
			WebElement product = driver.findElement(By.cssSelector("h2[class='title text-center']"));
			return  product.isDisplayed();
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("ALL PRODUCTS page is Not Visible");
			return false;
		}
		

//		System.out.println(productvisible ? "ALL PRODUCTS page successfully" : "ALL PRODUCTS page Not successfully");
//		closeAd(driver);

	}

	public void enterProduct() {

		driver.findElement(By.id("search_product")).sendKeys("Jeans");
		closeAd(driver);
		driver.findElement(By.id("submit_search")).click();
//		System.out.println("Entered");

	}
	
	//all product list visible
	public boolean allProductsVisible() {
		try {
			js.executeScript("window.scrollTo(0,250)");
			WebElement allproduct = driver.findElement(By.xpath("//div[@class='features_items']"));
			 return allproduct.isDisplayed();
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("All products list is NOT visible");
			return false;
		}
		
		
		
	}
	
	

	public void firstViewProductBtmClick() {
		js.executeScript("arguments[0].scrollIntoView(true);",
				driver.findElement(By.xpath("//a[@href='/product_details/1']")));
		WebElement productLink = driver.findElement(By.xpath("//a[@href='/product_details/1']"));
		productLink.click();
	}
	
	

	public boolean[] verifyFirstProductDetails() {

		boolean[] res = new boolean[6];
		res[0]=driver.findElement(By.xpath("//h2[text()='Blue Top']")).isDisplayed();
		res[1]=driver.findElement(By.xpath("//p[text()='Category: Women > Tops']")).isDisplayed();
		res[2]=driver.findElement(By.xpath("//span[text()='Rs. 500']")).isDisplayed();
		res[3]=driver.findElement(By.xpath("//p[text()=' In Stock']")).isDisplayed();
		res[4]=driver.findElement(By.xpath("//p[text()=' New']")).isDisplayed();
		res[5]=driver.findElement(By.xpath("//p[text()=' Polo']")).isDisplayed();
 
		return res;
	}
	
		public boolean searchedProductText() {
		
			
				try {
					js.executeScript("window.scrollTo(0,250)");
					WebElement searchProd = driver.findElement(By.xpath("/html/body/section[2]/div/div/div[2]/div/h2"));
					 return searchProd.isDisplayed();
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("Searched product TEXT is NOT visible");
					return false;
				}
				
		

	}
		public boolean searchRelatedProduct() {
			
			try {
				closeAd(driver);
				WebElement Relproduct = driver.findElement(By.xpath("/html/body/section[2]/div/div/div[2]/div"));
				return  Relproduct.isDisplayed();
			} catch (Exception e) {
				// TODO: handle exception
				System.out.println("Related Searched PRODUCTS are Not Visible");
				return false;
			}
			

		}
		
		

}
