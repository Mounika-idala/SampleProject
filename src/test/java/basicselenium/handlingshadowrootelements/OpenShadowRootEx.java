package basicselenium.handlingshadowrootelements;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenShadowRootEx {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		//Identify shadow host- hold shadow root
		driver.findElement(By.xpath("//section[.='Shadow Root Elements']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[.='Shadow Root']")).click();
		//For open shadow root we should find the shadow host
		Thread.sleep(3000);
		SearchContext shadowhost = driver.findElement(By.xpath("//form//div[1]")).getShadowRoot();
		
		shadowhost.findElement(By.cssSelector("[type='text']")).sendKeys("mounika");
	}

}
