package basicselenium.framework.heplerattributes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SampleTest 
{
	public WebDriver driver;
	@Test(priority = 1)
	public void launch()
	{
		 driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://demowebshop.tricentis.com/");
	}
	@Test(priority = 3, dependsOnMethods = "launch")
	public void addToCart()
	{
		 driver.findElement(By.xpath("(//input[@value='Add to cart' ])[1]")).click();
		 
	}
	@Test(priority = 2)
	public void vote()
	{
		driver.findElement(By.id("pollanswers-1")).click();
		driver.findElement(By.id("vote-poll-1")).click();
	}
	

	

}
