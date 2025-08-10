package PageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class APIGateway extends BasePage{
	
	public APIGateway(WebDriver driver) {
		super(driver);
	}
	
	//locators
	@FindBy(xpath = "//ids-box[@data-osp-did='API Gateway']")
	WebElement APIGateway;
	
	@FindBy(xpath = "//div[@id='mnu_gen_setting_hdr']")
	WebElement Configuration;
	
	@FindBy(xpath = "//div[@id='mnu_gen_settings']")
	WebElement GeneralSettings;
	
	@FindBy(xpath = "//input[@id='exportEnable']")
	WebElement enableExport;
	
	//Action Methods
	public void clkAPIGateway() {
		APIGateway.click();
	}
	public void clkConfiguration() {
		Configuration.click();
	}
	public void clkGeneralSettings() {
		GeneralSettings.click();
	}
	public void clkenableExport() {
		//enableExport.click();
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", enableExport);
	}
}
