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

public class SCRMCORESEC_T2309DisablingexportofTargetendpointcredentialsandverifytheUpdateIncludeTargetEndpointCredentialsFlagauditevent extends BaseClass{
	
	@Test(groups= {"Smoke","Master"})
	public void verify_changeRolesAE_SRTransaction() throws InterruptedException {
		
		logger.info("**Navigate to OS**");
		
		NavigateApps na = new NavigateApps(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Thread.sleep(7000);
		na.clkmainMenu();
		na.searchOS("OS");
		na.clksetOS();
		
		//API Gateway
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
		as.clklogicalIdapi();
		//as.clkapiGateway();
		as.clkSearch();
		as.clkeventEnable();
		String eventEnable = as.clkeventEnable();
		logger.info("**Validating enabling event **");
		Assert.assertEquals(eventEnable, "Enable/Disable ...");
		System.out.println("Enable/Disable Export Target Endpoint Credentials event is created");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		logger.info("**Validating before Update values**");
		String beforeUpdate = as.eventTrueDisplayed();
		js.executeScript("window.scrollTo(807, 662);",beforeUpdate);
		Assert.assertEquals(beforeUpdate, "\"True\"");
		System.out.println("Before Update having value : True");
		logger.info("**Validating after Update values**");
		String afterUpdate = as.eventFalseDisplayed();
		js.executeScript("window.scrollTo(808, 662);",afterUpdate);
		Assert.assertEquals(afterUpdate, "\"False\"");
		System.out.println("After Update having value : False");
		driver.switchTo().defaultContent();
		logger.info("***Finished T2309***");
		}
	
}
