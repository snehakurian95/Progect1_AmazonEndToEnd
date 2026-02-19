package utility;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListenersLogic implements ITestListener
{
	public static WebDriver driver;
	@Override
	public void onTestSuccess(ITestResult result) 
	{		
		ITestListener.super.onTestSuccess(result);
		Reporter.log("Test is Pass");
		TakesScreenshot ts= (TakesScreenshot) driver;
		File source= ts.getScreenshotAs(OutputType.FILE);
		File destination= new File("C:\\Users\\alanv\\eclipse-workspace\\Project1\\Screenshots\\Pass\\pass"+format()+".png");
		try {
			FileHandler.copy(source, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void onTestFailure(ITestResult result) 
	{
		ITestListener.super.onTestFailure(result);
		Reporter.log("Test is Fail");
		TakesScreenshot ts= (TakesScreenshot) driver;
		File source= ts.getScreenshotAs(OutputType.FILE);
		File destination= new File("C:\\Users\\alanv\\eclipse-workspace\\Project1\\Screenshots\\Fail\\fail"+format()+".png");
		try {
			FileHandler.copy(source, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public String format() 
	{
		Date d1= new Date();
		Date d2= new Date (d1.getTime());
		String format1=   d2.toString();
		String date= format1.substring(8, 10);
		String month= format1.substring(4, 7);
		String hour= format1.substring(11, 13);
		String min= format1.substring(14, 16);
		String sec= format1.substring(17, 19);
		String year= format1.substring(24, 28);
		String format2 = date.concat(month).concat(hour).concat(min).concat(sec).concat(year);
		return format2;
		
	}
	

}
