package basicselenium.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocarorsUsingCSS {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.partialLinkText("in")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".email")).sendKeys("mounika.idala@gmail.com");
		driver.findElement(By.cssSelector("#Password")).sendKeys("mounika");
		driver.findElement(By.cssSelector("[value='Log in']")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("a[class='ico-logout']")).click();
		Thread.sleep(2000);
		driver.quit();
		
		
		

	}

}
