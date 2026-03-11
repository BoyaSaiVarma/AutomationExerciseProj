package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Basic.Base;

public class AccountCreatPage extends Base {
	
	
	public boolean verifyAccCreated() {
		try {
			closeAd(driver);
			js.executeScript("window.scrollTo(0,200)");
			WebElement acc= driver.findElement(By.xpath("//h2[@class='title text-center']/b"));
			return acc.isDisplayed();
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Account Created is NOT visbile");
			return false;
		}
		

		
		
		

	}
	
	public void clickContinueBtn() {
		closeAd(driver);
		js.executeScript("arguments[0].scrollIntoView(true)", driver.findElement(By.cssSelector("a[data-qa='continue-button']")));
		driver.findElement(By.cssSelector("a[data-qa='continue-button']")).click();
		//a[data-qa='continue-button']
	}	
	
	

}
