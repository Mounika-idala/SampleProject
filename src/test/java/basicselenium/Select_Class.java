package basicselenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Select_Class {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/books");
		driver.findElement(By.partialLinkText("Books")).click();
		WebElement sortby=driver.findElement(By.id("products-orderby"));
		Select selsortby= new Select(sortby);
		selsortby.selectByVisibleText("Name: A to Z");
		System.out.println(selsortby.isMultiple());
		
//		List<WebElement>seloption=selsortby.getOptions();
//		for (WebElement Element : seloption) 
//		{
//			System.out.println(Element.getText());
//		}
		
		WebElement dis=driver.findElement(By.id("products-pagesize"));
		
		Select dis_select= new Select(dis);
		List<WebElement> list_dis=dis_select.getOptions();
		for (WebElement webElement : list_dis) {
			System.out.println(webElement.getText());
		}
	
	}

}
