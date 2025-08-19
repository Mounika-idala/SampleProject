package basicselenium.waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FluentWaitEx {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement reg=driver.findElement(By.xpath("//a[.='Register']"));
		FluentWait mywait=new FluentWait(driver);
		mywait.pollingEvery(Duration.ofSeconds(2));
		mywait.withTimeout(Duration.ofSeconds(7));
		mywait.until(ExpectedConditions.elementToBeClickable(reg));
		reg.click();
		driver.quit();
		

	}

}
