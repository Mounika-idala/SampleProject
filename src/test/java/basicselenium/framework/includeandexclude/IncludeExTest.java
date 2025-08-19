package basicselenium.framework.includeandexclude;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class IncludeExTest 
{
	public WebDriver driver;
	@Test
	public void launch()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
	}
	@Test
	public void subscribe()
	{
		driver.findElement(By.id("newsletter-email")).sendKeys("abc@gmail.com");
		driver.findElement(By.id("newsletter-subscribe-button")).click();
	}
	@Test
	public void poll()
	{
		driver.findElement(By.id("pollanswers-2")).click();
		driver.findElement(By.id("vote-poll-1")).click();
	}
	@Test
	public void search()
	{
		driver.findElement(By.id("small-searchterms")).sendKeys("iphone");
		driver.findElement(By.cssSelector("[value='Search']")).click();
	}
	@Test
	public void cart()
	{
		driver.findElement(By.className("ico-cart")).click();
	}
	

}
