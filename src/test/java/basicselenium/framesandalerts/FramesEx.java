package basicselenium.framesandalerts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FramesEx {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Frames.html");
		driver.findElement(By.xpath("//a[.='Iframe with in an Iframe']")).click();
		Thread.sleep(2000);
		WebElement frame1=driver.findElement(By.xpath("(//iframe[@src='MultipleFrames.html'])"));
		driver.switchTo().frame(frame1);
		WebElement frame2=driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
		driver.switchTo().frame(frame2);
		WebElement txt=driver.findElement(By.xpath("//input[@type='text']"));
		txt.sendKeys("hii");
		
		

	}

}
