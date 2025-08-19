package basicselenium.dataproviders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SearchTest1 
{
	//In this, We are taking the data from another class 
	@Test(dataProvider = "SearchTestData",dataProviderClass = SearchTest.class)
	public void AdvanceSearch(String URL,String search)
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.findElement(By.id("small-searchterms")).sendKeys(search);
		driver.findElement(By.cssSelector("[value='Search']")).click();
		driver.findElement(By.cssSelector("#As")).click();
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
		String text = driver.findElement(By.xpath("//strong[@class='result']")).getText();
		System.out.println(text);
	}

}
