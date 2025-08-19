package basicselenium.webelementmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExampleUsingActions {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		//sendkeys()
		driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
        //clear()
		Thread.sleep(2000);
		driver.findElement(By.id("small-searchterms")).clear();
		driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
		//click()
		//driver.findElement(By.xpath("//input[@value='Search']")).click();
		//submit()
		driver.findElement(By.xpath("//input[@value='Search']")).submit();
		
	}

}
