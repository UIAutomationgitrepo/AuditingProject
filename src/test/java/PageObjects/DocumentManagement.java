package PageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DocumentManagement extends BasePage {
	
	public DocumentManagement(WebDriver driver) {
		super(driver);
	}
	
	//locators
	@FindBy(xpath = "//ids-box[@data-osp-did='Document Management']")
	WebElement DocumentManagement;
	
	@FindBy(xpath = "//button[@class='ibtn-white ibtn-sm ibtn-circle']")
	WebElement Menu;
	
	@FindBy(xpath= "//li[@id='Configuration-header']")
	WebElement Configure;
	
	@FindBy(xpath="//a[contains(text(),'Languages')]")
	WebElement Languages;
	
	@FindBy(xpath="//button[@data-e2e-id='languages-add']")
	WebElement addLanguage;
	
	@FindBy(xpath="//input[@name='filterLanguages']")
	WebElement searchLanguage;
	
	@FindBy(xpath="//td[contains(text(),'en-GB')]")
	WebElement English;
	
	@FindBy(xpath="//button[@class='button-modal-success']")
	WebElement selectOk;
	
	@FindBy(xpath="//td[contains(text(),'en-GB')]")
	WebElement verifyLanguage;
	
	@FindBy(xpath="//input[@id='select-English (United Kingdom)-language']")
	WebElement selectLanguage;
	
	@FindBy(xpath="//button[@data-e2e-id='languages-delete']")
	WebElement deleteLanguage;
	
	@FindBy(xpath="//button[@class='button-modal-success']")
	WebElement confirmDeletePopup;
	
	//Action Methods
	public void clkDocumentManagement() {
		DocumentManagement.click();
	}
	public void clkMenu() {
		Menu.click();
	}
	public void clkConfigure() {
		Configure.click();
	}
	public void clkLanguages() {
		Languages.click();
	}
	public void clkaddLanguage() {
		addLanguage.click();
	}
	public void searchLanguage(String language) {
		searchLanguage.sendKeys(language);
		searchLanguage.sendKeys(Keys.ENTER);
	}
	public void clkEnglish() {
		English.click();
	}
	public void clkselectOk() {
		selectOk.click();
	}
	public String verifyLanguage() {
		try {
			return (verifyLanguage.getText());
		}
		catch(Exception e) {
			return (e.getMessage());
		}
	}
	public void clkselectLanguage() {
		//selectLanguage.click();
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", selectLanguage);
	}
	public void clkdeleteLanguage() {
		deleteLanguage.click();
	}
	public void clkconfirmDeletePopup() {
		confirmDeletePopup.click();
	}
}
