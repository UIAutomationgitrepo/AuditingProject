package PageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Security_AuditSearch extends BasePage{
	
	public Security_AuditSearch(WebDriver driver) {
		super(driver);
	}
	
	//locators
	@FindBy(xpath = "//ids-box[@data-osp-did='Security']")
	WebElement Security;
	
	@FindBy(xpath = "//button[@class='btn-icon application-menu-trigger applicationMenuRTL']" )
	//@FindBy(xpath="//span[@id='appHeaderMenuIcon']")
	WebElement mainMenu;
	
	@FindBy(linkText = "Auditing and Monitoring")
	WebElement auditingandMonitoring;
	
	@FindBy(xpath = "//div[@id='auditeventsearch']")
	WebElement auditEventSearch;
	
	@FindBy(xpath = "//input[@id='ddlLogicalId-shdo']")
	WebElement logicalIdDropdown;
	
	//@FindBy(xpath = "//select[@id='ddlLogicalId']")
	@FindBy(xpath="//div[@class='searchControlAlig']")
	WebElement logicalId;
	
	@FindBy(xpath="//li[@data-val='lid://infor.daf']")
	WebElement clklogicalIddaf;
	
	@FindBy(xpath="//li[@data-val='lid://infor.ionapi.ionapi']")
	WebElement clklogicalIdapi;
	
	@FindBy(xpath = "//button[@id='btnEventSearch']")
	WebElement search;
	
	@FindBy(xpath="//h4[@title='Create Language']")
	WebElement eventcreateLanguage;
	
	@FindBy(xpath ="//div[@style='top:0px;height:16px;']//span//span")
	WebElement addvaluenotDisplayed;
	
	@FindBy(xpath ="//span[contains(text(),'{}')]")
	WebElement deletevaluenotDisplayed;
	
	@FindBy(xpath="//div[@style='top:16px;height:16px;']//span//span[@class='mtk5']")
	WebElement valueDisplayed;
	
	@FindBy(xpath="//h4[@title='Delete Language']")
	WebElement eventdeleteLanguage;
	
	@FindBy(xpath="//h4[@title='Enable/Disable Export Target Endpoint Credentials']")
	WebElement eventEnable;
	
	@FindBy(xpath="//div[@data-uri='inmemory://model/2']//span[contains(text(),'True')]")
	WebElement eventTrue;
	
	@FindBy(xpath="//div[@data-uri='inmemory://model/1']//span[contains(text(),'False')]")
	WebElement eventFalse;
	
	@FindBy(xpath="//span[@id='detailsEmailID']")
	WebElement verifyenGB;
	
	@FindBy(xpath="//span[@id='detailsEmailID']")
	WebElement verifyEnableDisable;
	
	//Validating the audit fields
	@FindBy(xpath="//input[@id='txtTenantId']")
	WebElement verifyTenantid;
	@SuppressWarnings("deprecation")
	public String verifyTenantid() {
		return verifyTenantid.getAttribute("value");
	}
	
	@FindBy(xpath="//input[@id='txtActor']")
	WebElement verifyUser;
	
	@FindBy(xpath="//input[@id='txtTransactionName']")
	WebElement tranName;
	@SuppressWarnings("deprecation")
	public String tranName() {
		return tranName.getAttribute("value");
	}
	
	@FindBy(xpath="//input[@id='txtLogTime']")
	WebElement logTime;
	
	@FindBy(xpath="//input[@id='txtOutCome']")
	WebElement verifyOutcome;
	@SuppressWarnings("deprecation")
	public String verifyOutcome() {
		return verifyOutcome.getAttribute("value");
	}
	
	@FindBy(xpath="//input[@id='txtAuditEventType']")
	WebElement verifyAuditEventType;
	@SuppressWarnings("deprecation")
	public String verifyAuditEventType() {
		return verifyAuditEventType.getAttribute("value");
	}
	
	@FindBy(xpath="//input[@id='txtSeverity']")
	WebElement verifySeverity;
	@SuppressWarnings("deprecation")
	public String verifySeverity() {
		return verifySeverity.getAttribute("value");
	}
	
	@FindBy(xpath="//input[@id='txtLogicalId']")
	WebElement verifyLogicalId;
	public String verifyLogicalId() {
		return verifyLogicalId.getAttribute("value");
	}
	
	@FindBy(xpath="//input[@id='txtEntityType']")
	WebElement verifyentityType;
	public String verifyentityType() {
		return verifyentityType.getAttribute("value");
	}
	
	@FindBy(xpath="//input[@id='txtAuditEntityId']")
	WebElement verifyentityId;
	public String verifyentityId() {
		return verifyentityId.getAttribute("value");
	}
	
	//Action Methods
	public void clkSecurity() {
		Security.click();
	}
	public void clkmainMenu() {
		mainMenu.click();
	}
	public void clkAuditingandMonitoring() {
		auditingandMonitoring.click();
	}
	public void clkauditEventSearch() {
		auditEventSearch.click();
	}
	public void clklogicalIdDropdown() {
		logicalIdDropdown.click();
		//((JavascriptExecutor) driver).executeScript("arguments[0].click();", logicalIdDropdown);
	}
	public void clklogicalIddaf() {
		//logicalId.click();
		//((JavascriptExecutor) driver).executeScript("arguments[0].click();", logicalId);
	/*	Select s = new Select(logicalId);
		s.selectByValue("lid://infor.daf");*/
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", clklogicalIddaf);
	}
/*	public void clkdaf() {
		daf.click();
	}*/
	public void clkSearch() {
		search.click();
	}
	public String clkcreateLanguage() {
		eventcreateLanguage.click();
		try {
			return (eventcreateLanguage.getText());
		}
		catch(Exception e) {
			return (e.getMessage());
		}
	}
	public String addvaluenotDisplayed() {
		try {
			return (addvaluenotDisplayed.getText());
		}
		catch(Exception e) {
			return (e.getMessage());
		}
	}
	public String deletevaluenotDisplayed() {
		try {
			return (deletevaluenotDisplayed.getText());
		}
		catch(Exception e) {
			return (e.getMessage());
		}
	}
	public String valueDisplayed() {
		try {
			return (valueDisplayed.getText());
		}
		catch(Exception e) {
			return (e.getMessage());
		}
	}
	public String clkdeleteLanguage() {
		eventdeleteLanguage.click();
		try {
			return (eventdeleteLanguage.getText());
		}
		catch(Exception e) {
			return (e.getMessage());
		}
	}
	/*public void clkapiGateway() {
		apiGateway.click();
	}*/
	public void clklogicalIdapi() {
		//logicalId.click();
		//((JavascriptExecutor) driver).executeScript("arguments[0].click();", logicalId);
		/*WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement dropdown = wait.until(ExpectedConditions.visibilityOf(logicalId));
		Select s = new Select(dropdown);
		s.selectByValue("lid://infor.ionapi.ionapi");*/
		//clklogicalIdapi.click();
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", clklogicalIdapi);
	}
	public String clkeventEnable() {
		eventEnable.click();
		try {
			return (eventEnable.getText());
		}
		catch(Exception e) {
			return (e.getMessage());
		}
	}
	@SuppressWarnings("deprecation")
	public String verifyUser() {
		return verifyUser.getAttribute("value");
	}

	public String eventTrueDisplayed() {
		try {
			return (eventTrue.getText());
		}
		catch(Exception e) {
			return (e.getMessage());
		}
	}
	public String eventFalseDisplayed() {
		try {
			return (eventFalse.getText());
		}
		catch(Exception e) {
			return (e.getMessage());
		}
	}
	public String verifyenGB() {
		try {
			return (verifyenGB.getText());
		}
		catch(Exception e) {
			return (e.getMessage());
		}
	}
	public String verifyEnableDisable() {
		try {
			return (verifyEnableDisable.getText());
		}
		catch(Exception e) {
			return (e.getMessage());
		}
	}

}	
