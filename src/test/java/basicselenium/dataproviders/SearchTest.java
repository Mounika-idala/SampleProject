package basicselenium.dataproviders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SearchTest 
{
	@DataProvider(name="SearchTestData")
	public Object[][]  testdata()
	{
		Object[][] data=new Object[1][2];
		data[0][0]="https://demowebshop.tricentis.com/";
		data[0][1]="Mobiles";
		
		return data;
		
	}
	@Test(dataProvider = "SearchTestData")
	public void search(String URL,String search)
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.findElement(By.id("small-searchterms")).sendKeys(search);
		driver.findElement(By.cssSelector("[value='Search']")).click();
		
	}

}
