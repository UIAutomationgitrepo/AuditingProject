package PageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class NavigateApps extends BasePage {

	public NavigateApps(WebDriver driver) {
		
		super(driver);
	}
	
	//locators
	@FindBy(xpath="//ids-button[@id='osp-nav-launcher']")
	WebElement mainMenu;
	
	@FindBy(xpath="//ids-search-field[@id='osp-al-search']")
	WebElement searchOSRoot;
	
	@FindBy(xpath="//ids-text[@data-osp-id='osp-al-search-app-name']")
	//@FindBy(xpath="//ids-layout-flex[@class='al-item-header osp-item-hvr application is-selected']")
	WebElement setOS;
	
/*	@FindBy(xpath = "//ids-box[@data-osp-did='Portal']")
	WebElement Portal;*/
	
	//ActionMethods
	public void clkmainMenu() {
		//WebElement mainMenu = (WebElement) js.executeScript("return arguments[0].shadowRoot.querySelector('.field-height-md color-variant-alternate ids-icon-button hide-focus');",mainMenuHost);
		mainMenu.click();
	}
	public void searchOS(String app) {
		WebElement searchOS= (WebElement) ((JavascriptExecutor) driver).executeScript("return arguments[0].shadowRoot.querySelector('#osp-al-search-internal');", searchOSRoot);
		searchOS.sendKeys(app);
	}
	public void clksetOS() {
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//ids-layout-flex[@class='al-item-header osp-item-hvr application is-selected']"))).click();
		setOS.click();
		
	}

}
