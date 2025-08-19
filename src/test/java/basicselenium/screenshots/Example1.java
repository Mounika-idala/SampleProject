package basicselenium.screenshots;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Example1 {

	public static void main(String[] args) throws IOException 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
//		TakesScreenshot ts=(TakesScreenshot)driver;
//		File src = ts.getScreenshotAs(OutputType.FILE);
//		File dest=new File("./Screenshot/HomePage.png");
//		FileHandler.copy(src, dest);
		//Screenshot for webElement
		WebElement search = driver.findElement(By.id("small-searchterms"));
		
		File srcfile=search.getScreenshotAs(OutputType.FILE);
		File destfile=new File("./Screenshot/SeachTextbox.png");
		FileHandler.copy(srcfile, destfile);
		

	}

}
