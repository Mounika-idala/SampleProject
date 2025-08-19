package pom_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage 
{
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="small-searchterms")
	WebElement searchtext;
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement searchbutton;
	@FindBy(className="ico-register")
	WebElement register;
	
	public void searchtextfeild(String txt)
	{
		searchtext.sendKeys(txt);
	}
	
	public void searchbutton()
	{
		searchbutton.click();
	}
	public void registerlink()
	{
		register.click();
	}

}
