package basicselenium.dropdowns;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Example1 {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/books");
		driver.findElement(By.xpath("//a[contains(text(),'Books')]")).click();
		Thread.sleep(2000);
	    WebElement sortby = driver.findElement(By.name("products-orderby"));
	    Select myselect=new Select(sortby);
	    //selectbyvisibleText()
	    myselect.selectByVisibleText("Created on");
	    
	    WebElement display = driver.findElement(By.name("products-pagesize"));
	    Select myselect1=new Select(display);
	    //selectbyindex
	    myselect1.selectByIndex(2);
	    
	    
	    

	}

}
