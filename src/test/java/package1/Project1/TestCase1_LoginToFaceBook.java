package package1.Project1;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase1_LoginToFaceBook 
{
	@Test
	public void withvvalidCredentials() 
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		LoginPageFacebook loginpage= new LoginPageFacebook(driver);
		loginpage.enterusername();
		loginpage.enterpassword();
		loginpage.eclicklogin();
		
	}

}
