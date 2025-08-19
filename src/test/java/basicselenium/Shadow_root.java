package basicselenium;

import java.awt.Desktop.Action;
import java.io.Serial;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Shadow_root {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/shadow?sublist=0");
		Actions action= new Actions(driver);
//		Thread.sleep(2000);
//		WebElement shadow_root=driver.findElement(By.xpath("(//section[contains(text(),'Shadow Root')])[1]"));
//		Thread.sleep(2000);
//		action.scrollToElement(shadow_root).click().perform();
//	 SearchContext 	getshadowuser=driver.findElement(By.xpath("//form/div[1]")).getShadowRoot();
//	 getshadowuser.findElement(By.cssSelector("input[type=\"text\"]")).sendKeys("nik");
//	 
//	 SearchContext 	getshadowpass=driver.findElement(By.xpath("//form/div[2]")).getShadowRoot();
//	 getshadowpass.findElement(By.cssSelector("input[type=\"text\"]")).sendKeys("nik");
//		//driver.findElement(By.xpath("(//section[contains(text(),'Shadow Root')])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//h1[text()='Login']")).click();
		action.sendKeys(Keys.TAB).perform();
		action.sendKeys("nik").perform();
		action.sendKeys(Keys.TAB).perform();
		action.sendKeys("darade").perform();

	}

}
