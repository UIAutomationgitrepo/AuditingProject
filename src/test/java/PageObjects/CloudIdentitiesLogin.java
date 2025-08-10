package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CloudIdentitiesLogin extends BasePage{
	
	public CloudIdentitiesLogin (WebDriver driver) {
		
		super(driver);
	}
	
	//locators
	@FindBy(xpath = "//div[@id='div_authentication_service_guid']" )
	WebElement cloudIdentities;
	
	@FindBy(xpath = "//input[@id='username']")
	WebElement txtUsername;

	@FindBy(xpath = "//input[@id='pass']")
	WebElement txtPassword;

	@FindBy(xpath = "//span[@id='login-button-text']")
	WebElement btnSignin;
	
	@FindBy(xpath = "//button[@id='osp-ntf-close']")
	WebElement popUp;
	
	
	//Action methods
	public void clkcloudIdentites() 
	{
		cloudIdentities.click();
	}
	
	public void setUsername(String un){
		txtUsername.sendKeys(un);
	}
	
	public void setPassword(String pwd) {
		txtPassword.sendKeys(pwd);
	}
	
	public void clkSignin() {
		//sol1
		btnSignin.click();
		
		//sol2
		//Actions act = new Actions(driver);
		//act.moveToElement(btnSignin).click().perform();
		
		//sol3
		//JavascriptExecutor js = (JavascriptExecutor)driver;
		//js.executeScript("arguments[0].click();", btnSignin);
		
		//sol4
		//btnSignin.sendKeys(Keys.RETURN);
		
	}
	
	public void clkpopUp() {
		popUp.click();
	}
	
}
