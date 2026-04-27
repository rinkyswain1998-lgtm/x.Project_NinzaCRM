package extentsReports;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class To_Learn_ExtentReports {
	
	@Test
	public void test() {
		
		//step 1:Create object for ExtentSparkReporter class and pass the file path.
		ExtentSparkReporter spark = new ExtentSparkReporter ("./reports/ReportFile.html");
		
		//step 2:Create object for ExtentReports
		ExtentReports report = new ExtentReports();
		
		// step 3: attach spark to report
		report.attachReporter(spark);
		
		// step 4: create step and store in local variable of return type ExtentTest
		
		ExtentTest test = report.createTest("Sample Report");
		//step 5 : log message
		//test.log(Status.PASS,"test case pass");
		//test.log(Status.FAIL,"test case fail");
		
		test.log(Status.INFO, "Mandatory Skip Status");
		test.log(Status.SKIP, "test case skipped");
		
		/**
		 * Test Execution
		 */
		
		
		// step 6: save the report
		report.flush();
		
		
		
		
	}

}
