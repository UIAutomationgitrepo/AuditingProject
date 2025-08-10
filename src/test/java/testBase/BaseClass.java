package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.Properties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import PageObjects.CloudIdentitiesLogin;
import PageObjects.LogOut;
public class BaseClass {
public static WebDriver driver;
public Logger logger;
public Properties p;

	@BeforeClass(groups= {"Smoke","Master"})
	@Parameters({"os","browser"})
	public void login(String os, String browser) throws IOException {
		
		//ExtentReports
		String path=System.getProperty("user.dir")+"\\reports\\index.html";
	
		
		//Loading config.properties file
	    FileReader file = new FileReader("./src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		
		switch(browser.toLowerCase()) {
		case "edge" : driver = new EdgeDriver(); break;
		case "chrome" : driver = new ChromeDriver(); break;
		case "firefox" : driver = new FirefoxDriver();break;
		default: System.out.println("Invalid browser name"); return;
		}
		
		logger = LogManager.getLogger(this.getClass());
		
	    driver.get(p.getProperty("t20_tenant_url"));
		driver.manage().window().maximize();
		
		CloudIdentitiesLogin ci = new CloudIdentitiesLogin(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		ci.clkcloudIdentites();
		ci.setUsername(p.getProperty("Username"));
		ci.setPassword(p.getProperty("Password")); 
		/*ci.setUsername("inforossts01@infor.com");
		ci.setPassword("!Nfor@#$%^3");*/
		ci.clkSignin();
        /*// Open the link in a new tab using JavaScript
        ((JavascriptExecutor) driver).executeScript("window.open(arguments[0], '_blank');", "https://mingle-ci-portal.mingle.inforos.dev.inforcloudsuite.com/v2/STSTEST_AX9");

        // Switch to the new tab
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));*/
		//ci.clkpopUp();
		ci.clkpopUp();
	}
	
	@AfterClass(groups= {"Smoke","Master"})
	public void logout() {
		LogOut lo = new LogOut(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, 0);");
		lo.clkUserMenu();
		lo.clkSignOut();
		
		String logOutConfirm = lo.logOutMsg();
		Assert.assertEquals(logOutConfirm, "Logout Successful");
		driver.quit();
	}
	public String captureScreen(String tname) throws IOException{
		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File sourceFile = ts.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath = System.getProperty("user.dir")+"\\screenshots\\" + tname+ "_" + timeStamp + ".png";	
		File targetFile = new File(targetFilePath);
		sourceFile.renameTo(targetFile);
		
		return targetFilePath;
	}
}
