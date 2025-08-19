package basicselenium.mouseandkeyboardactions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActionsEx3 {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
		Actions myaction=new Actions(driver);
		//draganddrop
//		WebElement source=driver.findElement(By.id("box5"));
//		WebElement target=driver.findElement(By.id("box105"));
//		myaction.dragAndDrop(source, target).perform();
		
		//click and hold
		WebElement source=driver.findElement(By.id("box5"));
		WebElement target=driver.findElement(By.id("box105"));
		myaction.clickAndHold(source).moveToElement(target).click().perform();
		

	}

}
