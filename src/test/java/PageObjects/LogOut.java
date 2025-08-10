package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogOut extends BasePage {

	public LogOut(WebDriver driver) {
		
		super(driver);
	}
	
	//locators
	@FindBy(xpath = "//ids-menu-button[@id='osp-nav-user-profile']")
	WebElement UserMenu;	
	
	@FindBy(xpath = "//ids-menu-item[@id='osp-nav-menu-signout']")
	WebElement SignOut;
	
	@FindBy(xpath = "//div[contains(text(),'Logout Successful')]")
	WebElement logoutSuccess;
	
	//Action Methods
	public void clkUserMenu() {
		UserMenu.click();
	}
	
	public void clkSignOut() {
		SignOut.click();
	}
	
	public String logOutMsg() {
		try {
			return (logoutSuccess.getText());
		}
		catch(Exception e) {
			return (e.getMessage());
		}
	}
}
