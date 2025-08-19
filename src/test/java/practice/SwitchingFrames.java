package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class SwitchingFrames {

	public static void main(String[] args) 
	{
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui/frames/multiple?sublist=2");
		WebElement frame1 = driver.findElement(By.xpath("(//iframe[contains(@class,'w-full')])[1]"));
		driver.switchTo().frame(frame1);
		driver.findElement(By.cssSelector("#email")).sendKeys("Admin@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Admin@1234");
		driver.findElement(By.id("confirm-password")).sendKeys("Admin@1234");

		driver.findElement(By.id("submitButton")).click();
		driver.switchTo().defaultContent();
		WebElement frame2 = driver.findElement(By.xpath("(//iframe[contains(@class,'w-full')])[2]"));
		driver.switchTo().frame(frame2);
		driver.findElement(By.id("username")).sendKeys("SuperAdmin@gmail.com");
		driver.findElement(By.id("password")).sendKeys("SuperAdmin@1234");
		driver.findElement(By.xpath("//button[.='Login']")).click();
		driver.close();
		
		
	}

}
