package amazon;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchResultPage 
{
	WebDriver driver;
	//Step1:
	@FindBy(xpath="(//a[@class='a-link-normal s-no-outline'])[1]")
	WebElement product1st;
	
	//Step1:
	//Now create separate method these 4
	
	public void clicking1stProduct() 
	{
		product1st.click();
	}
	
	
	//Step3:
	//has to make the constructor public because need to call this constructor from diff package
	public SearchResultPage(WebDriver driver) 
	{
		PageFactory.initElements(driver, this);
	}

}
