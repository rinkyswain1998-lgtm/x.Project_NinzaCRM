package org.ninzacrm.campaign.module;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC003_VerifyUserIsAbleToCreateCampaignWithAllFeildsTest {

	@Test
	public void tc002_VerifyUserIsAbleToCreateCampaignWithAllFeilds() throws InterruptedException {
				
				//create object for genericUtility classes
				Org.ninzacrm.genericutility.JavaUtility jutil =new Org.ninzacrm.genericutility.JavaUtility();
				
				//read data from external file
				String RANDOMDATA = jutil.toGenerateRandomData();
				
				//create object for EdgeDriver
				WebDriver driver= new EdgeDriver();
						
				
				//maximize browser
				driver.manage().window().maximize();
						
				//implicit wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
						
			
				//navigate to URL
				driver.get("http://49.249.28.218:8098/");
				
				//login
				driver.findElement(By.xpath("//input[@id='username']")).sendKeys("rmgyantra");
				driver.findElement(By.xpath("//input[@id='inputPassword']")).sendKeys("rmgy@9999");
				driver.findElement(By.xpath("//button[@type='submit']")).submit();
				
				//VerifyuUserIsAbleToCreateCampaignWithAllFeilds - TestScript
				driver.findElement(By.linkText("Campaigns")).click();
				driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();

				driver.findElement(By.xpath("//input[@name='campaignName']")).sendKeys("BS"+RANDOMDATA);
				driver.findElement(By.xpath("//input[@name='campaignStatus']")).sendKeys("Active");
				driver.findElement(By.xpath("//input[@name='expectedCloseDate']")).sendKeys("05-04-2026"+RANDOMDATA);
				driver.findElement(By.xpath("//input[@name='targetAudience']")).sendKeys("MEN"+RANDOMDATA);
				driver.findElement(By.xpath("//textarea[@name='description']")).sendKeys("ACJHJH"+RANDOMDATA);
				driver.findElement(By.xpath("//input[@name='targetSize']")).sendKeys("1000");
				driver.findElement(By.xpath("//button[@type='submit']")).submit();
				
				//validation
				Thread.sleep(1000);
				
				String EXPECTEDRESULT = "BS"+RANDOMDATA;
				System.out.println(EXPECTEDRESULT);
				Actions act =new Actions(driver);
				
				WebElement TOASTMESSAGE = driver.findElement(By.xpath("//div[@class='Toastify__toast-container Toastify__toast-container--top-right']"));
						
			     act.moveToElement(TOASTMESSAGE).perform();
			     
			     String ACTUALRESULT = TOASTMESSAGE.getText();

			     System.out.println(ACTUALRESULT);
			     
			     if(ACTUALRESULT.contains(EXPECTEDRESULT)) {
			    	 
			    	 Reporter.log("PASS", true);
			    	 
			     }else {
			    	 
			    	 Reporter.log("FAIL", true);
			    	 
			     }
			     driver.findElement(By.xpath("//button[text()='✖︎']")).click();
				
			   
				//logout
				WebElement USERICON = driver.findElement(By.xpath("//div[@class='user-icon']"));
				
				act.moveToElement(USERICON).perform();
				
				driver.findElement(By.xpath("//div[contains(text(),'Logout')]"));
				//close browser
				driver.quit();		
			}
}
