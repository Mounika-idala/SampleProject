package basicselenium.framesandalerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsEx {

	public static void main(String[] args) 
	{
		WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        //click for JS Alert
//        driver.findElement(By.xpath("//button[.='Click for JS Alert']")).click();
//        Alert myalert=driver.switchTo().alert();
//        myalert.accept();
        
        //click for JS Prompt
        driver.findElement(By.xpath("//button[.='Click for JS Prompt']")).click();
        Alert myalert=driver.switchTo().alert();
        myalert.sendKeys("Hii");
        myalert.accept();
        String txt = driver.findElement(By.id("result")).getText();
        System.out.println(txt);
        

	}

}
