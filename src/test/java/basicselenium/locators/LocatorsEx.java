package basicselenium.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsEx {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Register")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("gender-female")).click();
		driver.findElement(By.name("FirstName")).sendKeys("Mounika");
		driver.findElement(By.name("LastName")).sendKeys("I");
		driver.findElement(By.id("Email")).sendKeys("mounika.idala@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("mounika");
		driver.findElement(By.name("ConfirmPassword")).sendKeys("mounika");
		driver.findElement(By.id("register-button")).click();
		driver.quit();
		
		
		
	
		

	}

}
