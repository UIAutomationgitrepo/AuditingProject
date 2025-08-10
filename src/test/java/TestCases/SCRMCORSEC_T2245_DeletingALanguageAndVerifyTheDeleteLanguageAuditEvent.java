package TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import PageObjects.DocumentManagement;
import PageObjects.NavigateApps;
import PageObjects.Security_AuditSearch;
import testBase.BaseClass;

public class SCRMCORSEC_T2245_DeletingALanguageAndVerifyTheDeleteLanguageAuditEvent extends BaseClass{

	@Test(groups= {"Master"})
	public void verify_changeRolesAE_SRTransaction() throws InterruptedException {
		
		logger.info("**Navigate to OS**");
		NavigateApps na = new NavigateApps(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Thread.sleep(7000);
		na.clkmainMenu();
		na.searchOS("OS");
		na.clksetOS();
		
		//IDM
		logger.info("**Navigate to IDM**");
		DocumentManagement idm = new DocumentManagement(driver);
		idm.clkDocumentManagement();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement outerFrame = driver.findElement(By.xpath("//iframe[@data-osp-id='daf']"));
		driver.switchTo().frame(outerFrame);
		WebElement innerFrame = driver.findElement(By.xpath("//iframe[@id='clientFrame']"));
		driver.switchTo().frame(innerFrame);
		idm.clkMenu();
		idm.clkConfigure();
		idm.clkLanguages();
		idm.clkselectLanguage();
		idm.clkdeleteLanguage();
		idm.clkconfirmDeletePopup();
		//idm.clkselectOk();
		//String verLang = idm.verifyLanguage();
		//Assert.assertEquals(verLang, "en-GB");
		Thread.sleep(10000);
		driver.switchTo().defaultContent();
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		na.clkmainMenu();
		na.clksetOS();
		
		//Audit Search
		logger.info("**Navigate to Security**");
		Security_AuditSearch as = new Security_AuditSearch(driver);
		as.clkSecurity();
		WebElement securityFrame = driver.findElement(By.xpath("//iframe[@data-osp-id='Security']"));
		driver.switchTo().frame(securityFrame);
		Thread.sleep(4000);
		as.clkmainMenu();
		as.clkAuditingandMonitoring();
		as.clkauditEventSearch();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Thread.sleep(4000);
		as.clklogicalIdDropdown();
		as.clklogicalIddaf();
	//	as.clkdaf();
		as.clkSearch();
		as.clkdeleteLanguage();
		String clkdeleteLanguage = as.clkdeleteLanguage();
		logger.info("**Validating deleting language event **");
		Assert.assertEquals(clkdeleteLanguage, "Delete Language");
		System.out.println("Delete Language event is created");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(727, 630);");  // scrolls down 
		logger.info("**Validating before update **");
		String beforeUpdate = as.valueDisplayed();
		Assert.assertEquals(beforeUpdate, "\"en-GB\"");
		System.out.println("Before Update having value : en-GB");
		js.executeScript("window.scrollBy(771, 598);");
		logger.info("**Validating after update **");
		String afterUpdate = as.deletevaluenotDisplayed();
		Assert.assertEquals(afterUpdate, "{}");
		System.out.println("After update having empty data");
		driver.switchTo().defaultContent();
		logger.info("***Finished T2245***");
	}
}
