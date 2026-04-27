package To_LearnTakeAScreenshot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakeScreenshotofWebPage {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		
		// type cast 
		TakesScreenshot ts = (TakesScreenshot)driver;
		//capturing screen
		File temp = ts.getScreenshotAs(OutputType.FILE);
		
		//create a destination file
		File dest =new File("");
		
		//copy temp into dest
		FileHandler.copy(temp, dest);

	}

}
