package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.helpers.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Login {
	
	public WebDriver driver;
	@BeforeTest
	public void login()
	{
	 driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	 driver.get("https://demowebshop.tricentis.com/");
	 System.out.println("login succefully");
	}
	
	@Test
	public void Search()
	{
	 driver.findElement(By.id("small-searchterms")).sendKeys("phones");
	 driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
	 System.out.println("search elemanet succesfully..");
	}
	
	@AfterTest
	public void close()
	{
		driver.quit();
		System.out.println("exit from application");
	}

}
