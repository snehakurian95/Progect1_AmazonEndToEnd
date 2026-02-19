package package1.Project1;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import amazon.HomePage;
import amazon.LoginPage;
import amazon.ProductPage;
import amazon.SearchResultPage;
import utility.BaseClass;
import utility.ListenersLogic;
import utility.RetryLogic;

@Listeners(ListenersLogic.class)
public class TestCase4_LoginAddToCart extends BaseClass 
{
	@Test (retryAnalyzer= RetryLogic.class)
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
		
		SearchResultPage searchPage = new SearchResultPage(driver);
		searchPage.clicking1stProduct();
		
		ProductPage product= new ProductPage(driver);
		product.addingProductToCart(driver);
		
	}

}
