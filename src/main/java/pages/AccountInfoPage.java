package pages;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
 
import Basic.Base;
 
public class AccountInfoPage extends Base {
	public boolean accInfoVerify() {
		try {
			js.executeScript("window.scrollTo(0,200)");
			WebElement af= driver.findElement(By.xpath("//b[text() = 'Enter Account Information']"));
			return af.isDisplayed();
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Enter Account Information Text  is NOT visible");
			return false;
		}
//		System.out.println("Enter Account Information\r\n is visible");
 
	}
	public void enterInfo() {
		driver.findElement(By.id("id_gender1")).click();
		//*[@id="password"]
        driver.findElement(By.id("password")).sendKeys("ssss1");
        //*[@id="days"]
 
        Select selectDay = new Select(driver.findElement(By.id("days")));
        selectDay.selectByValue("23");
        Select selectMonth = new Select(driver.findElement(By.id("months")));
        selectMonth.selectByValue("2");

        Select selectYear = new Select(driver.findElement(By.id("years")));
        selectYear.selectByValue("2002");

        driver.findElement(By.id("newsletter")).click();
        driver.findElement(By.id("optin")).click();
        driver.findElement(By.id("first_name")).sendKeys("sai");
        driver.findElement(By.id("last_name")).sendKeys("sss");
        driver.findElement(By.id("company")).sendKeys("xyz");
        driver.findElement(By.id("address1")).sendKeys("abc");
        driver.findElement(By.id("address2")).sendKeys("def");

        Select selectCou = new Select(driver.findElement(By.id("country")));
        selectCou.selectByVisibleText("India");
        driver.findElement(By.id("state")).sendKeys("gst");
        driver.findElement(By.id("city")).sendKeys("atp");
        driver.findElement(By.id("zipcode")).sendKeys("515");
        driver.findElement(By.id("mobile_number")).sendKeys("86881");
        driver.findElement(By.xpath("//button[@type='submit' and @data-qa='create-account']")).click();
	}

}