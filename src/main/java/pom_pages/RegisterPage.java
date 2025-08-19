package pom_pages;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage 
{
	public RegisterPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="gender-female")
	WebElement gender;
	
	@FindBy(id="FirstName")
	WebElement fname;
	
	@FindBy(id="LastName")
	WebElement lname;
	
	@FindBy(id="Email")
	WebElement email;
	
	@FindBy(id="Password")
	WebElement pwd;
	
	@FindBy(id="ConfirmPassword")
	WebElement cpwd;
	
	@FindBy(id="register-button")
	WebElement register;
	
	public void gender_radio()
	{
		gender.click();
	}
	public void firstName(String fn)
	{
		fname.sendKeys(fn);
	}
	public void lastName(String ln)
	{
		lname.sendKeys(ln);
	}
	public void email(String em)
	{
		email.sendKeys(em);
	}
	public void password(String pw)
	{
		pwd.sendKeys(pw);
	}
	public void confirmPassword(String cpw)
	{
		cpwd.sendKeys(cpw);
	}
	public void registerbutton()
	{
		register.click();
	}
	

}
