package basicselenium.framework.pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import pom_pages.HomePage;

public class HomePageSearch 
{
	@Test
	public void searchtext()
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		HomePage homepge=new HomePage(driver);
		homepge.searchtextfeild("mobiles");
		homepge.searchbutton();
	}

}
