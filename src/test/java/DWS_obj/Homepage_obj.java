package DWS_obj;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import DWS_cons.Home_page;

public class Homepage_obj {
	@Test
	public void homepage_obj()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		
		//obj of homepage
		Home_page home_page=new Home_page(driver);
		home_page.search_text("mobiles");
		home_page.submit_button1();
		
		//home_page.Registerlink();
		
		driver.close();
	}
}
