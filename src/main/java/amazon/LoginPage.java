package amazon;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage 
{
	WebDriver driver;
	//WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
	//Step1:
	@FindBy(xpath="//input[@name='email']")
	WebElement username;
	
	@FindBy(xpath="//input[@class='a-button-input']")
	WebElement continuebutton;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement password;
	
	@FindBy(xpath="//input[@id='signInSubmit']")
	WebElement signInButton;
	
	//Step1:
	//Now create separate method these 4
	
	public void enterUsername() 
	{
		//wait.until(ExpectedConditions.visibilityOf(username));
		username.sendKeys("snehakurian95@gmail.com");
	}
	public void clickContinueButton() 
	{
		//wait.until(ExpectedConditions.elementToBeClickable(continuebutton));
		continuebutton.click();
	}
	public void enterPassword() 
	{
		//wait.until(ExpectedConditions.visibilityOf(password));
		password.sendKeys("Myamazon!123");
	}
	public void clicksignInButton() 
	{
		//wait.until(ExpectedConditions.elementToBeClickable(signInButton));
		signInButton.click();
	}
	
	//Step3:
	//has to make the constructor public because need to call this constructor from diff package
	public LoginPage(WebDriver driver) 
	{
		PageFactory.initElements(driver, this);
	}

}
