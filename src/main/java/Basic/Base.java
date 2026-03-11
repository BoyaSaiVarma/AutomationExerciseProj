package Basic;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Base {
	
	public static ChromeDriver driver;
	public static WebDriverWait wait;
	public static JavascriptExecutor js;
	
	
	
	public static void setup() {
		driver = new ChromeDriver();
		  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		  js=(JavascriptExecutor)driver ;
		  
		driver.manage().window().maximize();
		driver.get("https://automationexercise.com/");
		
		
	}
	public static void closeAd(WebDriver driver) {
		//24 iframes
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
	
	
	public static void closeBrowser() {
		driver.quit();
	}
	
	
	

}
