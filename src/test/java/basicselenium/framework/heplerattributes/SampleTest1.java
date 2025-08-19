package basicselenium.framework.heplerattributes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SampleTest1 
{
	@Test(invocationCount = 4,threadPoolSize = 4)
	public void addToCart()
	{
		WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://demowebshop.tricentis.com/");
		 driver.findElement(By.xpath("(//input[@value='Add to cart' ])[1]")).click();
		
	}

	
}
