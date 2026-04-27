package dataProviderDemo;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Org.ninzacrm.objectrepository.LoginPage;


public class ReadMultipleDataFromExcelFile {
	
	@Test
	public void demo() throws Throwable  {
		
		FileInputStream fis = new FileInputStream ("./src/test/resource/testdata.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sheet = wb.getSheet();
		
		int lastrowcount = sheet.getLastRowNum();
		int lastcellcount = sheet.getRow(0).getLastCellNum();
		
		for(int i=1; i<=lastrowcount; i++) {
			Row row = sheet.getRow(i);
			for(int j=0;j <lastcellcount;j++) {
				String value = row.getCell(j).getStringCellValue();
				
				System.out.println(value);
			}
		}
		
		
	}
	
         @Test(dataProvider = "dataProviderMethod")
		
		public void demo(String CampaignName,String TargetSize, String TargetAudience,String ClosingDate, String Description) throws InterruptedException	{
			
        	 System.out.println(CampaignName);
        	 System.out.println(TargetSize);
        	 System.out.println(TargetAudience);
        	 System.out.println( ClosingDate);
        	 System.out.println( Description);
        	 
        	 
			//Thread.sleep(2000);
			
			//WebDriver driver = new ChromeDriver();
			 
			//Thread.sleep(2000);
			
			//driver.get("http://49.249.28.218:8098/");
			//Thread.sleep(2000);
           
			//LoginPage loginPage = new LoginPage(driver);
			
			//loginPage.getUsernameTextField().sendKeys(USERNAME);
			
			//Thread.sleep(2000);
			//loginPage.getPasswordTextField().sendKeys(PASSWORD);
		//	Thread.sleep(2000);

		//	driver.quit();
			
		
		
		
	}
	
	
	
	

}
