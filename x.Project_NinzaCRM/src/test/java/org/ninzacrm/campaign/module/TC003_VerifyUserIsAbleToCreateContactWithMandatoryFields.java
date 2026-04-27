package org.ninzacrm.campaign.module;

	import java.time.Duration;
	import java.util.ArrayList;
	import java.util.Set;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.testng.Reporter;
	import org.testng.annotations.Test;

import Org.ninzacrm.genericutility.JavaUtility;

	public class TC003_VerifyUserIsAbleToCreateContactWithMandatoryFields {
		
		
		@Test
		public void tc003_VerifyUserIsAbleToCreateContactWithMandatoryFields() throws InterruptedException {

			//Create object for genericUtility classes
					JavaUtility jutil = new JavaUtility();

					//read data from external resource file
					String RANDOMDATA = jutil.toGenerateRandomData();
					
					String RANDOMDATA1 = jutil.generateRandom10DigitNumber();

					//create object for EdgeDriver class
					WebDriver driver = new EdgeDriver();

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

					
					//VerifyUserIsAbleToCreateContactWithMandatoryFields - TestScript
					driver.findElement(By.linkText("Contacts")).click();
					driver.findElement(By.xpath("//span[text()='Create Contact']")).click();
					
					driver.findElement(By.xpath("//input[@name='organizationName']")).sendKeys("TCS"+RANDOMDATA);
					driver.findElement(By.xpath("//input[@name='title']")).sendKeys("TE");
					driver.findElement(By.xpath("//input[@name='contactName']")).sendKeys("Shristi");
					driver.findElement(By.xpath("//input[@name='mobile']")).sendKeys("9"+RANDOMDATA1);
					driver.findElement(By.xpath("//div[@class='form-group']//div//button[@type='button']//*[name()='svg']")).click();
					
					//switch to child window
					Set<String> windowhandles = driver.getWindowHandles();
					
					ArrayList<String> al = new ArrayList<String>(windowhandles);
					
					String childwindow=al.get(1);
					
					driver.switchTo().window(childwindow);
					
					
					driver.findElement(By.xpath("//tbody/tr[4]/td[7]/button[1]")).click();
					
					//switch to parent window
					
					String parentwindow=al.get(0);
					
					driver.switchTo().window(parentwindow);
					

					driver.findElement(By.xpath("//button[@type='submit']")).click();
					
					
					//validation
					Thread.sleep(1000);
					
					String EXPECTEDRESULT =RANDOMDATA;
					
					System.out.println(EXPECTEDRESULT);
					
					String EXPECTEDRESULT1 = RANDOMDATA1;
					
					Actions act = new Actions(driver);
					
					WebElement TOASTMESSAGE = driver.findElement(By.xpath("//div[@class='Toastify__toast-body']"));

					act.moveToElement(TOASTMESSAGE).perform();

					String ACTUALRESULT = TOASTMESSAGE.getText();

					System.out.println(ACTUALRESULT);
					
					String contactName = "Shristi";

					if(ACTUALRESULT.contains(contactName)) {
						Reporter.log("PASS", true);
					}
					else {
						Reporter.log("FAIL", true);
					}
					driver.findElement(By.xpath("//button[text()='✖︎']")).click();

					//log out
					WebElement USERICON = driver.findElement(By.xpath("//div[@class='user-icon']"));

					act.moveToElement(USERICON).perform();

					driver.findElement(By.xpath("//div[contains(text(),'Logout')]")).click();

					//close browser
					driver.quit();


				}
			}

