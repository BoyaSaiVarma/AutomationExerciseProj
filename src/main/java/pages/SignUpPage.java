package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Basic.Base;

public class SignUpPage extends Base {
    public boolean signUpVerify() {
    	
    	try {
    		closeAd(driver);
    		WebElement ele1 = driver.findElement(By.xpath("//div[@class='signup-form']//h2"));
    		return ele1.isDisplayed();
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("New User Sign Up is NOT visible");
			return false;
		}
    	
//		System.out.println("New User Sign Up is visible");
		
	}
								
	
	public void signUpDetails() {
		
	//*	js.executeScript("arguments[0].scrollIntoView(true)", driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[3]")));
		driver.findElement(By.cssSelector("input[placeholder='Name']")).sendKeys("ss1");
		driver.findElement(By.cssSelector("input[data-qa='signup-email']")).sendKeys("sai887uydsgu@gmail.com");
		closeAd(driver);
		driver.findElement(By.cssSelector("button[data-qa='signup-button']")).click();
		
		
	}
	public void signupExistedDetails() {
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[2]")).sendKeys("varma");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[3]")).sendKeys("varma0987@gmail.com");
		closeAd(driver);
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/button ")).click();
		
		
	}
	
	
	
	
	public boolean existedErrorMsg() {
		try {
			closeAd(driver);
			WebElement msg = driver.findElement(By.xpath("//form[@action='/signup']/p"));
			return msg.isDisplayed();
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Email Address already exist! TEXT is NOT visible");
			return false;
		}
		
//		System.out.println("Email Address already exist! is visible");
		
		
	}
	
	
	

}
