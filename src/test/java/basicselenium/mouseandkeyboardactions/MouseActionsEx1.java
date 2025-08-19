package basicselenium.mouseandkeyboardactions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActionsEx1 {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/books");
		Actions myaction=new Actions(driver);
		//movetoElement
		WebElement ele = driver.findElement(By.xpath("//a[contains(text(),'Computers')]"));
		myaction.moveToElement(ele).build().perform();

	}

}
