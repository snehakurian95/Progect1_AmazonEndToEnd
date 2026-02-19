package package1.Project1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageFacebook 
{
	WebDriver driver;
	//Step:1
	@FindBy(name="email") WebElement username; //This will point out the single webelement which is username
	@FindBy(name="pass") WebElement password;
	@FindBy(xpath="//button") WebElement loginbutton;
	
	//Step:2
	public void enterusername() 
	{
		username.sendKeys("snehakurian95@gmail.com");
	}
	public void enterpassword() 
	{
		password.sendKeys("Trustinhim@123");
	}
	public void eclicklogin() 
	{
		loginbutton.click();
	}
	
	//Step:3
	public LoginPageFacebook(WebDriver driver) //It is a constructor
	{
		PageFactory.initElements(driver, this);
	}
	
}
