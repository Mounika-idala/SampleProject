package basicselenium.framework.configurationannotations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SampleTest 
{
	public WebDriver driver;
	@BeforeTest
	public void launch()
	{
		 driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://demowebshop.tricentis.com/");
	}
	@Test
	public void addToCart()
	{
		 driver.findElement(By.xpath("(//input[@value='Add to cart' ])[1]")).click();
		 
	}
	@AfterTest()
	public void close()
	{
		driver.quit();	}

}
