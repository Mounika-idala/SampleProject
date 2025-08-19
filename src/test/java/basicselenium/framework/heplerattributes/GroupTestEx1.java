package basicselenium.framework.heplerattributes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GroupTestEx1
{
	@Test(groups = "SmokeTest")
	public void vote()
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.id("pollanswers-2")).click();
		driver.findElement(By.id("vote-poll-1")).click();
	}

}
