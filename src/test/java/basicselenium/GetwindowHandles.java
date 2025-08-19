package basicselenium;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetwindowHandles {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/");
			String parent=driver.getWindowHandle();
			System.out.println(parent);
			driver.findElement(By.partialLinkText("Facebook")).click();
			Set<String>childwindo=driver.getWindowHandles();
			
			for (String child : childwindo) {
				driver.switchTo().window(child);
				if (driver.getTitle().contains("Facebook")) {
					Thread.sleep(2000);
					driver.findElement(By.id("_r_3_")).sendKeys("n@gmail.com");
					Thread.sleep(3000);
					driver.close();
				}
			}
	}

}
