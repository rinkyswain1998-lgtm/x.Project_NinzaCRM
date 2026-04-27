package DemoTestCase2;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Org.ninzacrm.businessUtility.BaseClass;
import Org.ninzacrm.objectrepository.CampaignPage;
import Org.ninzacrm.objectrepository.CreateCampaignPage;
import Org.ninzacrm.objectrepository.DashboardPage;

@Listeners(Org.ninzacrm.genericutility.ListenerUtility.class)

public class TC001_VerifyUserIsAbleToCreateCampaignWithMandatoryFieldsImpementingConfigurationAnnotation extends BaseClass{
	//(retryAnalyzer = genericUtility.RetryAnalyzerUtility.class)
	
	@Test
	
	public void test() throws InterruptedException, IOException {
		Reporter.log("@test - Testcase and Validation",true);

		//RANDOM DATA
		String RANDOMDATA = jutil.toGenerateRandomData();

		//read data from external resource file
		String CAMPAIGNNAME = futil.readDataFormExcelFile("Sheet1", 3, 0)+RANDOMDATA;
		String TARGETSIZE = futil.readDataFormExcelFile("Sheet1", 3, 1);

		//VerifyUserIsAbleToCreateCampaignWithMandatoryFields - TestScript
		DashboardPage dashboardpage = new DashboardPage(driver);
		dashboardpage.getCampaignslink().click();
		
		//to click campaign button
		CampaignPage campaignpage = new CampaignPage(driver);
		campaignpage.getCreateCampaignButton().click();
		

		//hard wait
		Thread.sleep(1000);

		CreateCampaignPage createcampaignpage = new CreateCampaignPage(driver);
		
		createcampaignpage.getCampaignNameTextField().sendKeys(CAMPAIGNNAME);
		Thread.sleep(5000);
		createcampaignpage.getTargetSizeTextField().sendKeys(TARGETSIZE);
		createcampaignpage.getCreateCampaignButton().submit();

		//hard wait
		Thread.sleep(1000);

		String EXPECTEDRESULT = "Campaign "+CAMPAIGNNAME+ "Successfully Added";

		//hard wait
		Thread.sleep(3000);

		WebElement closeIcon = createcampaignpage.getToastMessageCloseIcon();
		wutil.toMoveToElement(driver, closeIcon);

		WebElement TOASTMESSAGE = createcampaignpage.getToastMessage();
		String ACTUALRESULT = TOASTMESSAGE.getText();

		//hard wait
		Thread.sleep(1000);

		Assert.assertEquals(ACTUALRESULT, EXPECTEDRESULT);
		
		System.out.println("@test done");
		//Reporter.log("Execution completed", true);
		


	}
}