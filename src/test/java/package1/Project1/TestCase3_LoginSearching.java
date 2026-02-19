package package1.Project1;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import amazon.HomePage;
import amazon.LoginPage;
import utility.BaseClass;
import utility.ListenersLogic;
import utility.RetryLogic;
@Listeners(ListenersLogic.class)
public class TestCase3_LoginSearching extends BaseClass
{
	@Test(retryAnalyzer=RetryLogic.class)
	public void withValidCredentials() 
	{
		HomePage homepage= new HomePage(driver);
		homepage.hoverOverOnAccountAndList(driver);
		homepage.clickSignIn();
		
		LoginPage loginpage= new LoginPage(driver);
		loginpage.enterUsername();
		loginpage.clickContinueButton();
		loginpage.enterPassword();
		loginpage.clicksignInButton();
		
		homepage.searchingProduct();
		
		
	}
}
