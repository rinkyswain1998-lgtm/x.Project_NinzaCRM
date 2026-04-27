package Org.ninzacrm.genericutility;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ListenerUtility implements ITestListener,ISuiteListener {
	ExtentReports reports;
	ExtentTest test;
	@Override
	public void onStart(ISuite suite) {
		Reporter.log("on start",true);
		//step 1:Create object for ExtentSparkReporter class and pass the file path.
				ExtentSparkReporter spark = new ExtentSparkReporter ("./reports/ReportFilefromLU.html");
				
				//step 2:Create object for ExtentReports
				  reports = new ExtentReports();
				
				// step 3: attach spark to report
				reports.attachReporter(spark);
				
				// step 4: create step and store in local variable of return type ExtentTest
				
				 test = reports.createTest("Sample Report");
	}

	

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("onTestSuccess",true);
		test.log(Status.PASS,"test case pass");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		Reporter.log("onTestFailure",true);
		
		// Create object for ChromeDriver class
		WebDriver driver = new ChromeDriver();
		
		// type cast
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		// capturing screen
		File temp = ts.getScreenshotAs(OutputType.FILE);
		
		//create a destination file 
		File dest = new File ("./errorshots/image.png");
		
		//copy temp into dest
		try {
			FileHandler.copy(temp, dest);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		test.log(Status.FAIL,"test case fail");

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log(" onTestSkipped",true);
		test.log(Status.SKIP, "test case skipped");

	}
	@Override
	public void onFinish(ISuite suite) {
		Reporter.log("on finish",true);
		reports .flush();
	}
	

}
