package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Basic.Base;

public class TestCasePage extends Base {
	
	public void clickTestCaseBtn() {
		closeAd(driver);
	//	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@href='/test_cases']/parent::li"))).click();
//		driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[5]/a")).click();

		driver.findElement(By.linkText("Test Cases")).click();
		
		System.out.println("Clicked TestCase BUtton");
		
	}
	
	public boolean visibleTests() {
		try {
			closeAd(driver);
			WebElement visible = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[@class='title text-center']/b")));
			return visible.isDisplayed();
		} catch (Exception e) {
			System.out.println("Test Cases Page is Not Visible" );
			return false;
			
		}
		
//		System.out.println(visTests ? "Test Cases Page Visible" : "Test Cases Page Not Visible" );
	

	}
	
}
