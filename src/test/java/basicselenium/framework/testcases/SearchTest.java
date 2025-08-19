package basicselenium.framework.testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SearchTest 
{
	@Test
	public void searchtest()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com");
		driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
		driver.findElement(By.cssSelector("[type='submit']")).click();
		driver.quit();
	}

}
