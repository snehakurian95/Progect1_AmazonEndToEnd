package amazon;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage 
{
	WebDriver driver;
	//Step1:
	@FindBy(id="add-to-cart-button")
	WebElement addtocart;
	

	//Step1:
	//Now create separate method these 4
	
	public void addingProductToCart(WebDriver driver) 
	{
		Set<String> ids=  driver.getWindowHandles();
		Iterator<String> parentchild= ids.iterator();
		String parentid = parentchild.next();
		String childid = parentchild.next();
		driver.switchTo().window(childid);
	
		addtocart.click();
	}
	
	
	//Step3:
	//has to make the constructor public because need to call this constructor from diff package
	public ProductPage(WebDriver driver) 
	{
		PageFactory.initElements(driver, this);
	}

}
