package basicselenium.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLocatorsEx {

	public static void main(String[] args) 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		//toLeftOf() - search text field
		//driver.findElement(RelativeLocator.with(By.name("q")).toLeftOf(By.cssSelector("[value='Search']"))).sendKeys("mobiles");
        //toRigtOf() - search button
		//driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(By.name("q"))).click();
		//near()- log in
		driver.findElement(RelativeLocator.with(By.className("ico-login")).near(By.xpath("//a[text()='Register']"))).click();
		//above()
		driver.findElement(RelativeLocator.with(By.tagName("input")).above(By.id("Password"))).sendKeys("mounika.idala@gmail.com");
	    //below
		driver.findElement(RelativeLocator.with(By.tagName("input")).below(By.id("Email"))).sendKeys("mounika");
	}

}
