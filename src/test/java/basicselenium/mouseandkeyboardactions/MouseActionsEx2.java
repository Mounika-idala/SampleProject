package basicselenium.mouseandkeyboardactions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActionsEx2 {

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Actions myaction=new Actions(driver);
		//doubleclick()
//		WebElement button=driver.findElement(By.xpath("//button[contains(text(),'Double')]"));
//		Actions myaction=new Actions(driver);
//		myaction.doubleClick(button).build().perform();
		
		//contextclick()
		WebElement rightclick=driver.findElement(By.xpath("//span[contains(text(),'right')]"));
		myaction.contextClick(rightclick).build().perform();
		WebElement element=driver.findElement(By.xpath("//span[text()='Copy']"));
		myaction.moveToElement(element).click().perform();
		

	}

}
