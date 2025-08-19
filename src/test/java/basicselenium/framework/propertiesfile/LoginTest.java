package basicselenium.framework.propertiesfile;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginTest
{
	@Test
	public void Login() throws Exception
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/CommomData.properties");
		Properties pro=new Properties();
		pro.load(fis);
		String url=pro.getProperty("URL");
		String email=pro.getProperty("Email");
		String pwd=pro.getProperty("Password");
	
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys(email);
		driver.findElement(By.id("Password")).sendKeys(pwd);
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		
	}

}
