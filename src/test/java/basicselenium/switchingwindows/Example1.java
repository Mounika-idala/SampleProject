package basicselenium.switchingwindows;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class Example1 {

	public static void main(String[] args) 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		String parentwindow = driver.getWindowHandle();
		System.out.println(parentwindow);
		driver.findElement(By.xpath("//a[.='Facebook']")).click();
		 Set<String> win = driver.getWindowHandles();
		 System.out.println(win);
		for(String ele:win)
		{
			driver.switchTo().window(ele);
			if(driver.getTitle().contains("Facebook"))
			{
				
				driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys("abc@gmail.com");
			}
			driver.switchTo().window(parentwindow);
			
		}
		driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
		

	}

}
