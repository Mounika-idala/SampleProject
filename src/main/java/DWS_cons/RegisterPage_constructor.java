package DWS_cons;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage_constructor {
	public RegisterPage_constructor(WebDriver driver)
	{
		PageFactory.initElements(driver, this);	
	}
	
	@FindBy(id = "gender-female")
	WebElement gendercheckbox;
	
	@FindBy(id = "FirstName")
	WebElement firstnametextbox;
	
	@FindBy(id = "LastName")
	WebElement lastnametextbox;
	
	@FindBy(id = "Email")
	WebElement emailtextbox;
	
	@FindBy(id = "Password")
	WebElement passwordtextbox;
	
	@FindBy(id = "ConfirmPassword")
	WebElement confirmpasswordTextbox;
	
	@FindBy(id = "register-button")
	WebElement register_button;
	
	public void genderbox()
	{
	gendercheckbox.click();
	}
	
	public void firstname(String firstnameval)
	{
		firstnametextbox.sendKeys(firstnameval);
	}
	 
	public void lastname(String lastnameval)
	 {
		lastnametextbox.sendKeys(lastnameval);
	 }

	public void email(String emailval)
	{
		emailtextbox.sendKeys(emailval);
	}
	
	public void password(String passwordVal)
	{
		passwordtextbox.sendKeys(passwordVal);
	}
	
	public void cofirmpassword(String confirmpassVal)
	{
		confirmpasswordTextbox.sendKeys(confirmpassVal);
	}
	
	public void register()
	{
		register_button.click();
	}
}

