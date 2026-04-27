package dataProviderDemo;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import ObjectRepository.LoginPage;

public class DataProviderDemo {
	@DataProvider
	public Object [][]dataProviderMethod(){
		
		//String[][] String = {{"abc1@gmail.com","xyz"},
		//String[][] String = {"abc1@gmail.com","xyz"},
		//String[][] String = {"abc1@gmail.com","xyz"}},
	//	return stringrr;
		
		
	//	Object[][] objectarr=new Object[3][2];
		
	//	objectarr[0][0]="value1";
	//	objectarr[0][1]="value11";
		
	//	objectarr[1][0]="value2";
	//	objectarr[1][1]="value22";
		
	//	objectarr[2][0]="value3";
	//	objectarr[2][1]="value33";
	//	return objectarr;
	
	//	Object[][] obj = { {"acb1@gmail.com","xyz1"},
	//			           {"acb12@gmail.com","xyz1"},
	//			           {"acb123@gmail.com","xyz1"}};
	//	return obj;
FileInputStream fis = new FileInputStream ("./src/test/resource/testdata.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sheet = wb.getSheet();
		
		int lastrowcount = sheet.getLastRowNum();
		int lastcellcount = sheet.getRow(0).getLastCellNum();
		Object[][] objaar new Object[lastrowcount][lastcellcount];
		
		for(int i=1; i<=lastrowcount; i++) {
			
		
			Row row = sheet.getRow(i);
			for(int j=0;j <lastcellcount;j++) {
				objaar[i-1][j] = row.getCell(j).getStringCellValue();
				
				//System.out.println(value);
			}
		}
		return objaar;
	}
		
	  @Test(dataProvider = "dataProviderMethod")
		
			public void demo(String CampaignName,String TargetSize, String TargetAudience,String ClosingDate, String Description) throws InterruptedException	{
				
	        	 System.out.println(CampaignName);
	        	 System.out.println(TargetSize);
	        	 System.out.println(TargetAudience);
	        	 System.out.println( ClosingDate);
	        	 System.out.println( Description);
			
		//	Thread.sleep(2000);
			
			//WebDriver driver = new ChromeDriver();
			 
			//Thread.sleep(2000);
			
			//driver.get("http://49.249.28.218:8098/");
			//Thread.sleep(2000);
           
			//LoginPage loginPage = new LoginPage(driver);
			
			//loginPage.getUsernameTextField().sendKeys(USERNAME);
			
			//Thread.sleep(2000);
			//loginPage.getPasswordTextField().sendKeys(PASSWORD);
			//Thread.sleep(2000);

			//driver.quit();
			
	
			//System.out.println(USERNAME);
			//System.out.println(PASSWORD);	
				
		}
		
}
		
		
	
	
	
		
	
	
	
	
	


