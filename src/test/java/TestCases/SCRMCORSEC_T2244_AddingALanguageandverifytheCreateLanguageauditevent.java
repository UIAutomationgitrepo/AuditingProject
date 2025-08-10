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

public class SCRMCORSEC_T2244_AddingALanguageandverifytheCreateLanguageauditevent extends BaseClass{

	@Test(groups= {"Smoke","Master"})
	public void verify_changeRolesAE_SRTransaction() throws InterruptedException {
		
		logger.info("**Navigate to OS**");
		NavigateApps na = new NavigateApps(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Thread.sleep(7000);
		na.clkmainMenu();
		na.searchOS("OS");
		na.clksetOS();
		
/*		//IDM
		logger.info("**Navigate to IDM**");
		DocumentManagement idm = new DocumentManagement(driver);
		idm.clkDocumentManagement();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement outerframe = driver.findElement(By.xpath("//iframe[@data-osp-id='daf']"));
		driver.switchTo().frame(outerframe);
		WebElement innerFrame = driver.findElement(By.xpath("//iframe[@id='clientFrame']"));
		driver.switchTo().frame(innerFrame);
		idm.clkMenu();
		idm.clkConfigure();
		idm.clkLanguages();
		idm.clkaddLanguage();
		idm.clkEnglish();
		idm.clkselectOk();
		String verifycreateLanguage = idm.verifyLanguage();
		if(verifycreateLanguage == "en-GB") {
			System.out.println("language added");
		}
		Thread.sleep(10000);
		driver.switchTo().defaultContent();
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		na.clkmainMenu();
		na.clksetOS();*/
		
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
		as.clkcreateLanguage();
		String clkcreateLanguage = as.clkcreateLanguage();
		logger.info("**Validating creating language event **");
		Assert.assertEquals(clkcreateLanguage, "Create Language");
		System.out.println("Create Language event is created");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(727, 630);");  // scrolls down 
		String verifyenGB=as.verifyenGB();
		Assert.assertEquals(verifyenGB, "en-GB");
		System.out.println("Event header: en-GB");
		logger.info("**Validating before update **");
		String beforeUpdate = as.addvaluenotDisplayed();
		Assert.assertEquals(beforeUpdate, " ");
		System.out.println("Before Update having empty data");
		String afterUpdate = as.valueDisplayed();
		logger.info("**Validating before update **");
		Assert.assertEquals(afterUpdate, "\"en-GB\"");
		System.out.println("After update having value : en-GB");
		driver.switchTo().defaultContent();
		logger.info("***Finished T2244***");
	}
}
