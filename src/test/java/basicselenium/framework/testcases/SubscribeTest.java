package basicselenium.framework.testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SubscribeTest 
{
	@Test
	public void subscribe()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com");
		driver.findElement(By.name("NewsletterEmail")).sendKeys("abc@gmail.com");
		driver.findElement(By.id("newsletter-subscribe-button")).click();
		driver.quit();
	}

}
