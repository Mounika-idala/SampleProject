package practice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.firefox.FirefoxDriver;

public class SwitchingWindowsEx 
{

	public static void main(String[] args) 
	{
		WebDriver driver=new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html#google_vignette");
		driver.findElement(By.id("newWindowsBtn")).click();
		String parentwin = driver.getWindowHandle();
		Set<String> childwin = driver.getWindowHandles();
		for(String windows:childwin)
		{
			driver.switchTo().window(windows);
			String title=driver.getTitle();
			System.out.println(title);
			if(title.contains("Basic Controls"))
			
			{
				
				driver.manage().window().maximize();
				driver.findElement(By.id("firstName")).sendKeys("Mounika");
				driver.findElement(By.id("lastName")).sendKeys("I");
				driver.findElement(By.id("femalerb")).click();
				driver.findElement(By.id("englishchbx")).click();
				driver.findElement(By.id("hindichbx")).click();
				driver.findElement(By.id("email")).sendKeys("mounika@gmail.com");
				driver.findElement(By.id("password")).sendKeys("mouni123");
				driver.findElement(By.id("registerbtn")).click();
				
			}
		}
		driver.switchTo().window(parentwin);
		driver.close();
		
	}

}
