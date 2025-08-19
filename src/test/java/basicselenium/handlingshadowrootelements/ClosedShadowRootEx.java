package basicselenium.handlingshadowrootelements;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClosedShadowRootEx {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/shadow/closed?sublist=1");
		Thread.sleep(3000);
		//For closed shadow root we use actions class
		//find the nearby element
		driver.findElement(By.xpath("//h1[.='Login']")).click();
		Actions action= new Actions(driver);
		action.sendKeys(Keys.TAB).perform();
		Thread.sleep(2000);
		action.sendKeys("mounika").perform();
		
		
		

	}

}
