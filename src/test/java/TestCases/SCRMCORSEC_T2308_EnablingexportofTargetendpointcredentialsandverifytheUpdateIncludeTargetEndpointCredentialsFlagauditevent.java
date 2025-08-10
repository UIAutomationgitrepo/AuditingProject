package TestCases;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import PageObjects.APIGateway;
import PageObjects.NavigateApps;
import PageObjects.Security_AuditSearch;
import testBase.BaseClass;

public class SCRMCORSEC_T2308_EnablingexportofTargetendpointcredentialsandverifytheUpdateIncludeTargetEndpointCredentialsFlagauditevent extends BaseClass{
	
	@Test(groups= {"Smoke","Master"})
	public void verify_changeRolesAE_SRTransaction() throws InterruptedException {
		
		logger.info("**Navigate to OS**");
		NavigateApps na = new NavigateApps(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Thread.sleep(7000);
		na.clkmainMenu();
		na.searchOS("OS");
		na.clksetOS();
		
/*		//API Gateway
		logger.info("**Navigate to API Gateway**");
		APIGateway api = new APIGateway(driver);
		api.clkAPIGateway();
		Thread.sleep(10000);
		WebElement APIGatewayFrame = driver.findElement(By.xpath("//iframe[@data-osp-id='ionapi']"));
		driver.switchTo().frame(APIGatewayFrame);
		api.clkConfiguration();
		api.clkGeneralSettings();
		Thread.sleep(4000);
		api.clkenableExport();
		driver.switchTo().defaultContent();
		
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
		Thread.sleep(7000);
		as.clklogicalIdDropdown();
		as.clklogicalIdapi();
		//as.clkapiGateway();
		as.clkSearch();
		as.clkeventEnable();
		logger.info("**Validating enabling event **");
		String eventEnable = as.clkeventEnable();
		Assert.assertEquals(eventEnable, "Enable/Disable ...");
		logger.info("**Validating enabling event **");
		System.out.println("Enable/Disable Export Target Endpoint Credentials event is created");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(727, 662);");// scrolls down
		Thread.sleep(5000);
		logger.info("**Validating event fields**");
		String verifyEnableDisable=as.verifyEnableDisable();
		Assert.assertEquals(verifyEnableDisable, "Enable/Disable Export Target Endpoint Credentials");
		System.out.println("Event header is displayed: Enable/Disable Export Target Endpoint Credentials");
		String verifyTenantid=as.verifyTenantid();
		Assert.assertEquals(verifyTenantid, "STSTEST3_PP4");
		System.out.println("Tenant field is displayed: STSTEST3_PP4");
		String verifyUser=as.verifyUser();
		Assert.assertEquals(verifyUser, "INCLUDETARGETEPCREDDURINGEXPORT");
		System.out.println("Username field is displayed: INCLUDETARGETEPCREDDURINGEXPORT");
		String tranName=as.tranName();
		Assert.assertEquals(tranName, "Update Include Target Endpoint Credentials Flag");
		System.out.println("Verified Transaction name");
		String verifyOutcome=as.verifyOutcome();
		Assert.assertEquals(verifyOutcome, "SUCCESS");
		System.out.println("Outcome field is displayed: SUCCESS");
		String verifyAuditEventType=as.verifyAuditEventType();
		Assert.assertEquals(verifyAuditEventType, "Application");
		System.out.println("AuditEventType field is displayed: Application");
		String verifySeverity=as.verifySeverity();
		Assert.assertEquals(verifySeverity, "HIGH");
		System.out.println("Severity field is displayed: lid://infor.ionapi.ionapi");
		String verifyLogicalId=as.verifyLogicalId();
		Assert.assertEquals(verifyLogicalId, "lid://infor.ionapi.ionapi");
		System.out.println("LogicalId field is displayed: lid://infor.ionapi.ionapi");
		String verifyentityType=as.verifyentityType();
		Assert.assertEquals(verifyentityType, "Configuration");
		System.out.println("entityType field is displayed: Configuration");
		String verifyentityId=as.verifyentityId();
		Assert.assertEquals(verifyentityId, "enable/disable export target endpoint credentials");
		System.out.println("entityType field is displayed: enable/disable export target endpoint credentials");
		logger.info("**Validating before Update values**");
		String beforeUpdate = as.eventTrueDisplayed();
		js.executeScript("window.scrollTo(807, 662);",beforeUpdate);
		Assert.assertEquals(beforeUpdate, "\"False\"");
		System.out.println("Before Update having value : False");
		logger.info("**Validating after Update values**");
		String afterUpdate = as.eventFalseDisplayed();
		js.executeScript("window.scrollTo(808, 662);",afterUpdate);
		Assert.assertEquals(afterUpdate, "\"True\"");
		System.out.println("After Update having value : True");
		driver.switchTo().defaultContent();
		logger.info("***Finished T2308***");
	}
}
