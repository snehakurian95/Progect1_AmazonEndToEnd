package amazon;
import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage 
{
	WebDriver driver;
	//WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
	
	//Step1:
	@FindBy(xpath="//div[@id='nav-link-accountList']")
	WebElement accountAndList; //This is a component
	
	@FindBy(xpath="//span[@class='nav-action-inner']")
	WebElement signIn;//This is a component
	
	@FindBy(xpath="//span[text()='Sign Out']")
	WebElement signOut;//This is a component
	
	@FindBy(id="twotabsearchtextbox")
    WebElement searchTextBox;
	
	//Step2:
	//Now create separate method these 2
	public void hoverOverOnAccountAndList(WebDriver driver) 
	{
		//wait.until(ExpectedConditions.visibilityOf(accountAndList));
		Actions a1= new Actions(driver);
		a1.moveToElement(accountAndList).perform();
	}
	public void clickSignIn() 
	{
		//wait.until(ExpectedConditions.elementToBeClickable(signIn));
		signIn.click();
	}
	public void searchingProduct() 
	{
		//wait.until(ExpectedConditions.visibilityOf(searchTextBox));
		searchTextBox.sendKeys("shoes"+Keys.ENTER);
	}
	public void clickSignOut() 
	{
		//wait.until(ExpectedConditions.elementToBeClickable(signOut));
		signOut.click();
	}
	
	//Step3:
	//has to make the constructor public because need to call this constructor from diff package
	public HomePage(WebDriver driver) 
	{
		PageFactory.initElements(driver, this);
	}

}
