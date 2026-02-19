package utility;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseClass extends ListenersLogic
{
	
	@Parameters("browser")
	@BeforeMethod
	public void launch(String name)  
	{
		if(name.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		if(name.equals("edge"))
		{
			driver=new EdgeDriver();
		}
		if(name.equals("firefox"))
		{
			driver=new FirefoxDriver();
		}
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		
	}
	@AfterMethod
	public void quit() throws InterruptedException 
	{
		Thread.sleep(3000);
		driver.quit();
	}

}
