package Org.ninzacrm.businessUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import GenericUtility.FileUtility;
import GenericUtility.JavaUtility;
import GenericUtility.WebDriverUtility;
import ObjectRepository.CampaignPage;
import ObjectRepository.ContactPage;
import ObjectRepository.CreateCampaignPage;
import ObjectRepository.CreateContactPage;
import ObjectRepository.DashboardPage;
import ObjectRepository.LoginPage;

public class BaseClass {
	
	public WebDriver driver = null;
	public static WebDriver sdriver = null;
	
	// create object for genericUtility classes
	public FileUtility futil = new  FileUtility();
	public WebDriverUtility wutil = new  WebDriverUtility();
	public JavaUtility jutil = new  JavaUtility() ;
	
	public DashboardPage dashboardPage;
	public CampaignPage campaignPage;
	public ContactPage contactPage;
	public CreateCampaignPage createCampaignPage;
	public CreateContactPage createContactPage;
	public LoginPage loginPage;
	
	@BeforeMethod
	public void beforemethod () throws IOException {
		Reporter.log("@beforemethod-login to application", true);
		String USERNAME = futil.readDataFromPropertiesFile("username");
		String PASSWORD = futil.readDataFromPropertiesFile("password");
		
		// Login
		LoginPage loginpage = new LoginPage(driver);
		loginpage.login(USERNAME,PASSWORD);
	}
	@AfterMethod
	public void aftermethod() throws InterruptedException {
		Reporter.log("@aftermethod-logout from application", true);
		dashboardPage = new DashboardPage(driver);
		dashboardPage.getToastMessageCloseIcon().click();
		
		Thread.sleep(500);
		
		wutil.toMoveToElement(driver, dashboardPage.getProfileButton());
		dashboardPage.getLogOutLink().click();
		
	}
	@BeforeClass
	public void beforeclass() throws IOException, InterruptedException {
		Reporter.log("@beforeclass - launch browser,maximize,implicitwait,navigate to URL", false);
		//Read data from external resource file
		String URL = futil.readDataFromPropertiesFile("url");
		// Create object for edgeDriver class
		//driver=new EdgeDriver();
		String BROWSER = futil.readDataFromPropertiesFile("chrome");
		if(BROWSER.equals("chrome"));
		
		//assign driver to sdriver
		sdriver=driver;
		
		//maximize
		wutil.toMaximize(driver);
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(1000);
		
		//navigate to URL
		
		driver.get(URL);
	}
	@AfterClass
	public void afterclass() {
		Reporter.log("@afterclass - close browser", true);
		//close
		driver.quit();
	}
	@BeforeTest
	public void beforetest() {
		Reporter.log("@beforetest-Starting reports", true);
		Reporter.log("starts report", true);
	}
	@AfterTest
	p
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
