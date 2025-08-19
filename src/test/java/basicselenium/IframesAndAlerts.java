package basicselenium;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class IframesAndAlerts {

	public static void main(String[] args) throws InterruptedException, IOException {
	//WebDriver driver = new ChromeDriver();
//	driver.get("https://demowebshop.tricentis.com/");
//	Thread.sleep(3000);
//	driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
//	driver.switchTo().alert().accept();
	
//	ChromeOptions option = new ChromeOptions();
//	option.addArguments("--disable-notification");
//	WebDriver driver = new ChromeDriver(option);
//	driver.get("https://www.easemytrip.com/");
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		//WebElement textbox=driver.findElement(By.id("small-searchterms"));
		
		
//		FluentWait wait = new FluentWait(driver);
//		wait.pollingEvery(Duration.ofSeconds(5));
//		wait.withTimeout(Duration.ofSeconds(15));
//		wait.until(ExpectedConditions.visibilityOf(textbox));
		
		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//		wait.until(ExpectedConditions.visibilityOf(textbox));
////		 
//		driver.findElement(By.id("small-searchterms")).sendKeys("nik");
//		driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
//		driver.quit();
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshot/creenshot1.png");
		org.openqa.selenium.io.FileHandler.copy(src, dest);
		System.out.println("Done with screenshot..");
	}

}
