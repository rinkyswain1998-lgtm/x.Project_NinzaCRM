package Org.ninzacrm.genericutility;



import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
	
	/**
	 * This method is used to fetch data from properties file.
	 * @param Key
	 * @return
	 * @throws IOException
	 */
	
	public String readDataFromPropertiesFile(String Key) throws IOException {
		
		//create object for file input stream
		FileInputStream fis =new FileInputStream("./src/test/resources/TestData.Properties");
		
		//create object for properties class
		Properties prop = new Properties();
		
		//load the data into script
		prop.load(fis);
		
		//fetch data from properties file using key
		String value = prop.getProperty(Key);
		
		//returning value
		return value;
	}
	/**
	 * This method is used to fetch data from excel file
	 * @param SheetName
	 * @param RowNum
	 * @param CellNum
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public String readDataFromExcelFile(String SheetName,int RowNum,int CellNum) throws EncryptedDocumentException, IOException {
		//create object for FileInputStream class
				FileInputStream fis = new FileInputStream("./src/test/resources/TestData.xml.xlsx");
				
				//create object for Properties class
				//Properties prop = new Properties();
				
				//open the excel
			    Workbook wb = WorkbookFactory.create(fis);
			       
			     //fetch data from excel
			     String value = wb.getSheet("Sheet1").getRow(RowNum).getCell(CellNum).getStringCellValue();
			     
			     return value;
			     
		}
		/**
		 * this method is used to read multiple data from excel file
		 * we can store it in object[][].
		 * @param SheetName
		 * @return
		 * @throws EncryptedDocumentException
		 */

            public Object[][] readMultipleDataFromExcel(String SheetName){


              FileInputStream fis = new FileInputStream ("./src/test/resource/testdata.xlsx");

                Workbook wb = WorkbookFactory.create(fis);

                Sheet sheet = wb.getSheet("Sheet");

                int lastrowcount = sheet.getLastRowNum();
                
                int lastcellcount = sheet.getRow(0).getLastCellNum();
                
                 Object[][] objaar new Object[lastrowcount][lastcellcount];

                             for(int i=1; i<=lastrowcount; i++) {
	

	                        Row row = sheet.getRow(i);
	                        
	                         for(int j=0; j < lastcellcount; j++) {
	                        	 
		              objaar[i-1][j] = row.getCell(j).getStringCellValue();
		
		                      //System.out.println(value);
	                       }
                        }
                           return objaar;
            }
}
                           
                           
                           
