package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Basic.Base;

public class LoginPage extends Base{
	
	
	
	public boolean visibleLogin() {
		try {
			WebElement login = driver.findElement(By.xpath("//div[@class='login-form']/h2"));
			closeAd(driver);
			return login.isDisplayed();
		} catch (Exception e) {
			System.out.println("Login to your account TEXT is NOT visible");
			return false;
			// TODO: handle exception
		}
		
//		System.out.println("Login to your account is visible successfully");

	}
	
	public void enterLoginDetails() {
		  driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("sai9@gmail.com");
		  driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("123");
//		  System.out.println("Details Entered Sucessfully");
	        
	}
	
	public void enterIncorrectLoginDetails() {
	
		  driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("sai44444@gmail.com");
		  driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("1db23");
		  System.out.println("enterIncorrectLoginDetails Entered Sucessfully");
	        
	}
	
	
	public void clickLoginBtn() {
		closeAd(driver);
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/button")).click();
//		System.out.println("login Button clicked");

	}
	
	
	public boolean incorrectLogin() {
		try {
			closeAd(driver);
			WebElement Invalid = driver.findElement(By.xpath("//form[@action='/login']/p"));
			return  Invalid.isDisplayed();
		} catch (Exception e) {
			// TODO: handle exception
			 System.out.println("Incorrect Login Text msg not visible!");
			 return false;
		}
		
//	    System.out.println( Invalidlogin?"Error msg visible! ": "Error msg not visible!");
		

	}
}

	
	
	
	

	