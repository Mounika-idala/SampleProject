package basicselenium.mouseandkeyboardactions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardActionsEx {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/books");
		Actions myaction=new Actions(driver);
		WebElement search=driver.findElement(By.name("q"));
		//sendkeys
		//myaction.moveToElement(search).click().sendKeys("mobiles").perform();
		
		//keysup and keysdown
		myaction.moveToElement(search).click().keyDown(Keys.SHIFT).sendKeys("mobiles").keyUp(Keys.SHIFT).perform();

	}

}
