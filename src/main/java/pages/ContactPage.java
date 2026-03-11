package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Basic.Base;

public class ContactPage extends Base{
	
	
	
	public boolean verifyGetInTouchText() {
		try {
			WebElement touch = driver.findElement(By.xpath("//div[@class='contact-form']//h2"));
			closeAd(driver);
			return touch.isDisplayed();
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("GET IN TOUCH TEXT is NOT visible");
			return false;

		}
		


//		System.out.println( ? "GET IN TOUCH is visible successfully ":" GET IN TOUCH is NOT visible");

	}
	
	public void enterContactDetails() {
		driver.findElement(By.cssSelector("input[data-qa='name']")).sendKeys("sai");
		driver.findElement(By.cssSelector("input[data-qa='email']")).sendKeys("sai1@gmail.com");
		driver.findElement(By.cssSelector("input[data-qa='subject']")).sendKeys("Hiiii");
		driver.findElement(By.cssSelector("textarea[data-qa='message']")).sendKeys("Helloo");
		
		driver.findElement(By.name("upload_file")).sendKeys("C:\\Users\\BO20587634\\Downloads\\demo1.txt");

	}
	
	public void clickContactSubmit() {
		driver.findElement(By.cssSelector("input[name='submit']")).click();
		 Alert alert = driver.switchTo().alert();
		   alert.accept();

	}
	
	public boolean verifyContactSubmissionMsg() {
		try {
			WebElement Submit = driver.findElement(By.xpath("//div[@class='status alert alert-success']"));
			closeAd(driver);
			return Submit.isDisplayed();
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Success! Your details have been submitted successfully TEXT is NOT Visible");
			return false;

		}
	}
		
  

	public void clickHomeBtn() {
		driver.findElement(By.cssSelector("a[class='btn btn-success']")).click();
		closeAd(driver);
	}
	

	
		
		
//		closeAd(driver);

//		System.out.println( ? "Home page is visible successfully" : "Home page is NOT visible");
//		closeAd(driver);
	
	
	
	
	
	
	

}
