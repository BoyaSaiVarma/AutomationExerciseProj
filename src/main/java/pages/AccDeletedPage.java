package pages;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
 
import Basic.Base;
 
public class AccDeletedPage extends Base{
	public boolean verifyuserName() {
		try {
			closeAd(driver);
			WebElement loginuser= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@class='fa fa-user']/parent::a")));
			return loginuser.isDisplayed();
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("login user with name is NOT visible");
			return false;
		}

	}
	public void clickLogoutBtn() {
		closeAd(driver);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@href='/logout']"))).click();
//		System.out.println("Delete Button clicked");

 
	}

	public void clickDelBtn() {
		closeAd(driver);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@href='/delete_account']"))).click();
	}

	public boolean verifyUserDel() {
		try {
			closeAd(driver);
			WebElement delacc= driver.findElement(By.xpath("//b[text()='Account Deleted!']"));
			return delacc.isDisplayed();
		} catch (Exception e) {
			System.out.println("Account Deleted TEXT is NOT visbile");
			return false;
		}
	}
	public void clickContinueBtn() {
		closeAd(driver);
		js.executeScript("window.scrollTo(0,250)");
		driver.findElement(By.xpath("//a[@data-qa ='continue-button']")).click();
	}

 
}

