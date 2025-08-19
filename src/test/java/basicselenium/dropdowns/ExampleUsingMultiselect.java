package basicselenium.dropdowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ExampleUsingMultiselect {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://selenium08.blogspot.com/2019/11/dropdown.html");
		WebElement country = driver.findElement(By.name("Month"));
		Select myselect=new Select(country);
		System.out.println(myselect.isMultiple());
		List<WebElement> opt=myselect.getOptions();
		for(WebElement l:opt)
		{
			System.out.println(l.getText());
		}
		//selectByIndex
        myselect.selectByIndex(2);
        //selectByValue
        myselect.selectByValue("July");
        //selectByVisibleText
        myselect.selectByVisibleText("October");
        
        Thread.sleep(2000);
        myselect.deselectByValue("Feb");
		
	}

}
