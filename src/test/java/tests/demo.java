package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo {
	
	
	
	
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("https://automationexercise.com/");
		

		closeAd(driver);
		driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[2]/a")).click();
		System.out.println("Product Btn clicked");

		WebElement product= driver.findElement(By.xpath("/html/body/section[2]/div/div/div[2]/div/h2"));
		boolean productvisible = product.isDisplayed();
		
		System.out.println(productvisible ?"ALL PRODUCTS page successfully": "ALL PRODUCTS page Not successfully");
		
		closeAd(driver);
		driver.findElement(By.id("search_product")).sendKeys("Jeans");
		closeAd(driver);
		driver.findElement(By.id("submit_search")).click();
		System.out.println("Entered");

			
		WebElement allproduct= driver.findElement(By.xpath("/html/body/section[2]/div/div/div[2]/div"));
		boolean allproductvisible = allproduct.isDisplayed();
		System.out.println(allproductvisible ?"ALL Related Products Visible": "ALL PRODUCTS are NOT Visible");
		
		
		driver.findElement(By.id("susbscribe_email")).sendKeys("gvsd@gmail.com");

	}

	public static void closeAd(WebDriver driver) {
	    List<WebElement> frames = driver.findElements(By.tagName("iframe"));

	    for (WebElement f : frames) {
	        try {
	            driver.switchTo().frame(f);
	            List<WebElement> clsBtn = driver.findElements(By.id("dismiss-button"));

	            if(clsBtn.size()>0) {
	            	clsBtn.get(0).click();
	            	System.out.println("ad closed");
	            }
	            
	            
	            
	        } catch (Exception e) {
	            
	        }
	        finally {
	        	driver.switchTo().defaultContent();
			}
	    }

	}

}
