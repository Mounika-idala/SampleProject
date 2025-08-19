package basicselenium.locators;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsUsingXpath {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("puma shoes");	
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		WebElement price=driver.findElement(By.xpath("(//a[contains(text(),'Hustle V2')])[1]/..//a[2]/descendant::div[@class='Nx9bqj']"));
		System.out.println(price.getText());
		price.click();
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//button[contains(@class,' I')]")).click();
		String parentwin = driver.getWindowHandle();
		Set<String> childwin = driver.getWindowHandles();
		for(String windows:childwin)
		{
			if(!windows.equals(parentwin)) {
			driver.switchTo().window(windows);
			driver.findElement(By.xpath("//button[normalize-space()='Buy Now']")).click();}
		}
	}

}
