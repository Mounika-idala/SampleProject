package basicselenium.webelementmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExampleUsingVerifications {

	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		//isSelected()
	    WebElement radiobutton = driver.findElement(By.id("pollanswers-1"));
	    radiobutton.click();
		System.out.println(radiobutton.isSelected());//true
		
		//isDisplayed()
		WebElement img = driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']"));
		System.out.println(img.isDisplayed());//true
		//isEnabled()
		WebElement button = driver.findElement(By.id("vote-poll-1"));
		System.out.println(button.isEnabled());//true

	}

}
