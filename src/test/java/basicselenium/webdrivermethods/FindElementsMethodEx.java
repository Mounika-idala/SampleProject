package basicselenium.webdrivermethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FindElementsMethodEx {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new FirefoxDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.findElement(By.name("q")).sendKeys("selenium");
		Thread.sleep(2000);
		List<WebElement> sugg = driver.findElements(By.xpath("(//div[@class='OBMEnb' and @role='presentation'])[1]//li"));
		for(int i=0;i<sugg.size();i++)
		{
			System.out.println(sugg.get(i).getText());
		}
		
		

	}

}
