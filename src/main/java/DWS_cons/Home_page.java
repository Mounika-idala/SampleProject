package DWS_cons;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home_page {
	//constructor
	public Home_page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	//webelement
	
	@FindBy(id = "small-searchterms")
	WebElement search_button;
	
	@FindBy(xpath = "//input[@type=\"submit\"]")
	WebElement submit_button;
	
	@FindBy(partialLinkText = "Register")
	WebElement registerlink;
	
	public void search_text(String searchval)
	{
		search_button.sendKeys(searchval);
	}
	
	public void submit_button1()
	{
		submit_button.click();
	}
	
	
	public void Registerlink()
	{
		registerlink.click();
	}
}
