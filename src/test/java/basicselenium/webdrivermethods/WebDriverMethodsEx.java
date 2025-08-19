package basicselenium.webdrivermethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethodsEx {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		//Title of the webpage
		String title = driver.getTitle();
		System.out.println(title);
		//url of the webpage
		String url = driver.getCurrentUrl();
		System.out.println(url);
//		String source = driver.getPageSource();
//		System.out.println();
		
		driver.navigate().to("https://demowebshop.tricentis.com/");
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();
		Thread.sleep(2000);
		driver.navigate().refresh();
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.manage().window().minimize();
		
		driver.quit();
		
		
		

	}

}
