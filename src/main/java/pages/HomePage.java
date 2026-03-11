package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import Basic.Base;

public class HomePage extends Base  {
	
	public void visibleHomePage(String homeLink) {
		try {
			Assert.assertEquals(driver.getCurrentUrl(), homeLink);
			System.out.println("Home Page visability Successfull.");
		} catch (Exception e) {
			System.out.println("!!Error in home Page Verification");
		}
	}
		
		 
	
	
	public void signUpButton() {
		closeAd(driver);
		driver.findElement(By.xpath("//i[@class='fa fa-lock']")).click();

	}
	
	
	public boolean verifySubscription() {
		
		try {
			js.executeScript("arguments[0].scrollIntoView(false)",driver.findElement(By.xpath("//div[@class='single-widget']/h2")));
			WebElement sub = driver.findElement(By.xpath("//div[@class='single-widget']/h2"));
		
			return sub.isDisplayed();
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("SUBSCRIPTION TEXT is Not visible successfully");
			return false;
		}
		
		
	//	closeAd(driver);
		//System.out.println(visiblesubscription ?"SUBSCRIPTION TEXT is visible successfully" :"SUBSCRIPTION TEXT is Not visible successfully");
		
		// TODO Auto-generated method stub

	}
	
	
	
	public void emailforSubscription() {
		
		driver.findElement(By.id("susbscribe_email")).sendKeys("bsai@gmail.com");
		closeAd(driver);
		driver.findElement(By.cssSelector("i[class='fa fa-arrow-circle-o-right']")).click();

	}
	
	public boolean verifySubsMessage() {
		try {
			WebElement submsg = driver.findElement(By.id("success-subscribe"));
			closeAd(driver);
			return submsg.isDisplayed();
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("You have been successfully subscribed! TEXT is Not visible");
			return false;
			
		}
	}
		
		
//		System.out.println(verifyMSG ?"You have been successfully subscribed! visibile" :"You have been successfully subscribed! Not visible");
		

	
	
	
	
	public void clickContactUsBtn() {

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@href='/contact_us']"))).click();
	}
	
	
	
	

}
