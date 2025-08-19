package basicselenium.webelementmethods;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExampleUsingGetters {

	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		//getText()
		String text=driver.findElement(By.cssSelector(".topic-html-content")).getText();
		System.out.println(text);
		//getAttribute()
		String attr = driver.findElement(By.name("q")).getAttribute("value");
		System.out.println(attr);
		//getCSSValue
		String css=driver.findElement(By.name("q")).getCssValue("font-size");
		System.out.println(css);
		//getLocation()
		Point loc=driver.findElement(By.cssSelector(".nivo-imageLink")).getLocation();
		System.out.println(loc);
		//getTagName()
		String tagname=driver.findElement(By.cssSelector("[value='Subscribe']")).getTagName();
		System.out.println(tagname);
		
		

	}

}
